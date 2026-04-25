package com.theendercore.not_enders_moustache.client.config

import me.fzzyhmstrs.fzzy_config.config.Config
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient.MODID
import com.theendercore.not_enders_moustache.client.NotEndersMoustacheClient.id

@Suppress("unused")
class NEMMConfig : Config(id(MODID)) {
    var renderInDev = true
}