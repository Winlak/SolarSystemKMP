package resources

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class Language {
    RUSSIAN, ENGLISH
}

object LocalizationManager {
    private val _currentLanguage = MutableStateFlow(Language.RUSSIAN)
    val currentLanguage: StateFlow<Language> = _currentLanguage.asStateFlow()
    
    fun setLanguage(language: Language) {
        _currentLanguage.value = language
    }
    
    fun getStrings(): StringResources {
        return when (_currentLanguage.value) {
            Language.RUSSIAN -> StringResources(
                appName = Strings.Ru.APP_NAME,
                viewButton = Strings.Ru.VIEW_BUTTON,
                errorPrefix = Strings.Ru.ERROR_PREFIX,
                loading = Strings.Ru.LOADING,
                aboutApp = Strings.Ru.ABOUT_APP,
                version = Strings.Ru.VERSION,
                developer = Strings.Ru.DEVELOPER,
                planetDetails = Strings.Ru.PLANET_DETAILS,
                back = Strings.Ru.BACK,
                mass = Strings.Ru.MASS,
                volume = Strings.Ru.VOLUME,
                source = Strings.Ru.SOURCE,
                wikiLink = Strings.Ru.WIKI_LINK
            )
            Language.ENGLISH -> StringResources(
                appName = Strings.En.APP_NAME,
                viewButton = Strings.En.VIEW_BUTTON,
                errorPrefix = Strings.En.ERROR_PREFIX,
                loading = Strings.En.LOADING,
                aboutApp = Strings.En.ABOUT_APP,
                version = Strings.En.VERSION,
                developer = Strings.En.DEVELOPER,
                planetDetails = Strings.En.PLANET_DETAILS,
                back = Strings.En.BACK,
                mass = Strings.En.MASS,
                volume = Strings.En.VOLUME,
                source = Strings.En.SOURCE,
                wikiLink = Strings.En.WIKI_LINK
            )
        }
    }
}

data class StringResources(
    val appName: String,
    val viewButton: String,
    val errorPrefix: String,
    val loading: String,
    val aboutApp: String,
    val version: String,
    val developer: String,
    val planetDetails: String,
    val back: String,
    val mass: String,
    val volume: String,
    val source: String,
    val wikiLink: String
)
