package org.teamvoided.template.client.config

import me.fzzyhmstrs.fzzy_config.config.Config
import org.teamvoided.template.client.NotEndersMoustacheClient.MODID
import org.teamvoided.template.client.NotEndersMoustacheClient.id

@Suppress("unused")
class NEMMConfig : Config(id(MODID)) {
    var renderInDev = true
}