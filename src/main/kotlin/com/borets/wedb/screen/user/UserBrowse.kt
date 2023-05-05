package com.borets.wedb.screen.user

import com.borets.wedb.entity.User
import io.jmix.ui.navigation.Route
import io.jmix.ui.screen.*

@UiController(value = "sec\$User.browse")
@UiDescriptor("user-browse.xml")
@LookupComponent("usersTable")
@Route("users")
open class UserBrowse : StandardLookup<User>()