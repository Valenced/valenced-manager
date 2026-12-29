package app.valenced.manager.utils

import app.valenced.manager.BuildConfig

object Constants {
    val TEAM_MEMBERS = listOf(
        TeamMember("Palm", "Lead developer", "palmdevs"),
        TeamMember("cocobo1", "Developer", "C0C0B01"),
    )

    val DUMMY_VERSION = DiscordVersion(1, 0, DiscordVersion.Type.STABLE)
}

object Intents {

    object Actions {
        const val INSTALL = "${BuildConfig.APPLICATION_ID}.intents.actions.INSTALL"
    }

    object Extras {
        const val VERSION = "${BuildConfig.APPLICATION_ID}.intents.extras.VERSION"
    }

}

object Channels {
    const val UPDATE = "${BuildConfig.APPLICATION_ID}.notifications.UPDATE"
    const val INSTALL = "${BuildConfig.APPLICATION_ID}.notifications.INSTALL"
}

data class TeamMember(
    val name: String,
    val role: String,
    val username: String = name
)