package com.borets.wedb.screen.units.unit;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Manufacturer;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.units.Unit;
import com.borets.wedb.helper.AccessHelper;
import com.borets.wedb.screenoptions.UnitEditScreenOption;
import com.borets.wedb.service.UnitDataService;
import io.jmix.core.*;
import io.jmix.core.metamodel.model.MetaClass;
import io.jmix.ui.Dialogs;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.action.DialogAction;
import io.jmix.ui.component.*;
import io.jmix.ui.icon.JmixIcon;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.model.InstanceLoader;
import io.jmix.ui.screen.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@UiDescriptor("unit-edit.xml")
@EditedEntityContainer("unitDc")
public abstract class UnitEdit<T extends Unit> extends StandardEditor<T> {
    static final String PART_NUMBER_SEARCH = "Part Number";
    static final String ONE_C_CODE_SEARCH = "1C Code";
    @Inject
    protected DataManager dataManager;
    @Inject
    protected Metadata metadata;
    @Inject
    protected Messages messages;
    @Inject
    protected ScreenBuilders screenBuilders;
    @Inject
    protected UnitDataService<T> unitDataService;
    @Inject
    protected EntityStates entityStates;
    @Inject
    protected Dialogs dialogs;
    @Inject
    protected MessageBundle messageBundle;
    @Inject
    private MetadataTools metadataTools;

    @Inject
    protected EntityPicker<CountryExt> countryField;
    @Inject
    protected EntitySuggestionField<Part> partNumberField;
    @Named("paramsGb")
    protected GroupBoxLayout paramsGb;
    @Inject
    protected TextField<String> partDescriptionField;
    @Inject
    protected RadioButtonGroup<String> rbGroup;
    @Inject
    protected Label<String> windowCaption;
    @Inject
    protected TextField<String> serialNumberField;
    @Inject
    protected TextField<String> partNumberStringField;

    @Value("${wedb.references.manufacturers.boretsId}")
    private String manufacturerId;

    private String serialNumber;
    @Autowired
    private AccessHelper accessHelper;


    @Subscribe
    public void onInit(InitEvent event) {
        if (event.getOptions() instanceof UnitEditScreenOption) {
            serialNumber = ((UnitEditScreenOption) event.getOptions()).getSerialNumber();
        }

        rbGroup.setOptionsList(Arrays.asList(PART_NUMBER_SEARCH, ONE_C_CODE_SEARCH));
        rbGroup.setValue(PART_NUMBER_SEARCH);

        serialNumberField.setRequired(isSerialNumberRequired());
    }


    @Subscribe
    public void onInitEntity(InitEntityEvent<T> event) {
        if (StringUtils.isNotEmpty(serialNumber))
            event.getEntity().setSerialNumber(serialNumber);
    }

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event) {
        //Загрузка перенесена сюда, поскольку при открытии по ссылке данные еще не перезагружены с edit-view
        getScreenData().loadAll();

        countryField.setEditable(getEditedEntity().getCountry() == null);

        setCaptions(getEditedEntity());
    }

    @Subscribe
    public void onAfterShow(AfterShowEvent event) {
        setFieldsModifications();
    }


    @Install(to = "partNumberField", subject = "searchExecutor")
    private List<Part> partNumberFieldSearchExecutor(String searchString, Map<String, Object> searchParams) {
        final Class<? extends Part> partClass = getEditedEntity().getAssociatedPartClass();
        MetaClass partMetaClass = metadata.getClass(partClass);
        searchString = QueryUtils.escapeForLike(searchString);

        String queryString;
        if (ONE_C_CODE_SEARCH.equals(rbGroup.getValue()))
            queryString = "select p from %s p, wedb_OneCCodeWchPartMap c where p.wtPartNumber = c.wCHPartNumber and cast(c.id varchar) like :number";
        else
            queryString = "select e from %s e where e.wtPartNumber like :number";
        queryString = String.format(queryString, partMetaClass.toString());
        return dataManager.load(Part.class)
                .query(queryString)
                .parameter("number", "%" + searchString + "%")
                .list();
    }

    @Subscribe("manufacturerField")
    protected void onManufacturerFieldValueChange(HasValue.ValueChangeEvent<Manufacturer> event) {
        final Manufacturer manufacturer = event.getValue();
        final boolean isBorets = manufacturer != null && UUID.fromString(manufacturerId).equals(manufacturer.getId());
        partNumberField.setValue(null);
        paramsGb.setVisible(!isBorets);
//        partNumberField.setVisible(isBorets);
        partNumberField.setRequired(isBorets);
        partNumberStringField.setVisible(!isBorets);
        partDescriptionField.setEditable(!isBorets);
    }

    @Subscribe(id = "unitDc", target = Target.DATA_CONTAINER)
    protected void onUnitDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<Unit> event) {
        if ("partNumber".equals(event.getProperty())) {
            final Part value = (Part) event.getValue();

            getEditedEntity().setPartDescription(value == null ? null : value.getName());
            getEditedEntity().setPartNumberString(value == null ? null : value.getWtPartNumber());
        }
    }

    @Subscribe("partNumberField.lookup")
    private void onPartNumberFieldLookup(Action.ActionPerformedEvent event) {
        screenBuilders.lookup(this.getEditedEntity().getAssociatedPartClass(), this)
                .withSelectHandler(parts -> getEditedEntity().setPartNumber(parts.iterator().next()))
                .show();
    }

    private void setCaptions(Unit item) {
        //Необходимо подписать таб и заголовок
        //TODO: Перенести формирование title в метод класса Unit?

        final String instanceName = metadataTools.getInstanceName(item);
        final String unitTypeMessage = messages.getMessage(PartType.class,
                PartType.class.getSimpleName() + "." + item.getUnitType().toString());
        final boolean isNew = entityStates.isNew(item);
        windowCaption.setValue(isNew ? "New " + unitTypeMessage : instanceName);
//        setCaption(isNew ? "New " + unitTypeMessage : instanceName);
    }

    @Override
    public void setEntityToEdit(T item) {
        super.setEntityToEdit(item);
        if (!entityStates.isNew(item)) {
            if (getEditedEntityContainer().getFetchPlan() != null) {
                @SuppressWarnings("unchecked") final InstanceLoader<T> editedEntityLoader = getEditedEntityLoader();
                editedEntityLoader.setLoadDelegate(loadContext -> {
                    final MetaClass metaClass = metadata.getClass(loadContext.getEntityMetaClass().getName());
                    final LoadContext<T> unitLoadContext = new LoadContext<T>(metaClass)
                            .setFetchPlan(loadContext.getFetchPlan())
                            .setId(item.getId());
                    return unitDataService.load(unitLoadContext, true);
                });
            }
        }
    }

    @Subscribe("serialNumberField")
    public void onSerialNumberFieldValueChange(HasValue.ValueChangeEvent<String> event) {
        final String value = event.getValue();
        if (event.isUserOriginated() && StringUtils.isNotEmpty(value)) {
            final List<Unit> existingUnits = dataManager.load(Unit.class)
                    .query("select e from wedb$Unit e where e.serialNumber = :serial")
                    .fetchPlan("unit-browse-view")
                    .parameter("serial", value)
                    .list();
            existingUnits.stream()
                    .filter(unit -> !unit.equals(getEditedEntity()))
                    .findFirst()
                    .ifPresent(unit ->
                            dialogs.createOptionDialog()
                                    .withCaption(messageBundle.getMessage("UnitCommonAttrFragment.Dialog.caption"))
                                    .withMessage(messageBundle.getMessage("UnitCommonAttrFragment.Dialog.message"))
                                    .withActions(
                                            new DialogAction(DialogAction.Type.OK)
                                                    .withCaption(messageBundle.getMessage("UnitCommonAttrFragment.Action.Proceed.caption"))
                                                    .withDescription(messageBundle.getMessage("UnitCommonAttrFragment.Action.Proceed.description")),
                                            new DialogAction(DialogAction.Type.OK)
                                                    .withCaption(messageBundle.getMessage("UnitCommonAttrFragment.Action.ShowExisting.caption"))
                                                    .withDescription(messageBundle.getMessage("UnitCommonAttrFragment.Action.ShowExisting.description"))
                                                    .withIcon(JmixIcon.SEARCH.source())
                                                    .withPrimary(true)
                                                    .withHandler(actionPerformedEvent -> {
                                                        final UnitBrowse lookup = screenBuilders.lookup(Unit.class, this)
                                                                .withScreenClass(UnitBrowse.class)
                                                                .withOpenMode(OpenMode.DIALOG)
                                                                .build();
                                                        lookup.setUnits(existingUnits);
                                                        lookup.show();
                                                    }))
                                    .show());
        }
    }

    protected boolean isSerialNumberRequired() {
        return true;
    }

    protected void setFieldsModifications() {
//        if (accessHelper.isUserAdmin()) return;
        if (UnitStatus.READY.equals(getEditedEntity().getStatus())) return;
        getWindow().getComponents().stream()
                .filter(Component.Editable.class::isInstance)
                .forEach(component -> ((Component.Editable) component).setEditable(false));

    }
}