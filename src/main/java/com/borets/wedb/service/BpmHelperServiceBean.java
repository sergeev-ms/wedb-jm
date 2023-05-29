//package com.borets.wedb.service;
//
//import com.borets.wedb.entity.User;
//import com.haulmont.cuba.core.global.DataManager;
//import io.jmix.core.common.util.ParamsMap;
//import org.springframework.stereotype.Service;
//
//import javax.inject.Inject;
//import java.util.List;
//
//@Service(BpmHelperService.NAME)
//public class BpmHelperServiceBean implements BpmHelperService {
//    @Inject
//    private DataManager dataManager;
//
//    @Override
//    public User getUserByRoleName(String roleName) {
//        return dataManager.load(User.class)
//                .query("select u from sec$UserRole ur join ur.role r join ur.user u where r.name = :roleName")
//                .setParameters(ParamsMap.of("roleName", roleName))
//                .one();
//    }
//
//    @Override
//    public List<User> getUsersByRoleName(String roleName) {
//        return dataManager.load(User.class)
//                .query("select u from sec$UserRole ur join ur.role r join ur.user u " +
//                        "where u.active = 1 and r.name = :roleName")
//                .setParameters(ParamsMap.of("roleName", roleName))
//                .list();
//    }
//}
