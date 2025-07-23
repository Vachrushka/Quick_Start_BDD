                Python
                Добавьте документирующие комментарии для каждой переменной, используя стандарт PEP 257 + PEP 8:
```python
package ru.lanit.at.utils;

public class ErrorMessage {
    # Определяет формат ошибки при использовании неподдерживаемого браузера.
    public static final String BROWSER_NOT_SUPPORTED = "Браузер [%s] не поддерживается"
    
    # Определяет формат ошибки при передаче номера вкладки, превышающего количество вкладок.
    public static final String BROWSER_TAB_NUMBER_MORE_THAN_TABS = "Номер [%d] переданной вкладки больше, чем количество вкладок"
    
    # Определяет формат ошибки при несовпадении ожидаемого и текущего URL-адреса.
    public static final String URL_NOT_EQUAL_ACTUAL = "Ожидаемый url [%s] не равен текущему [%s]"
    
    # Определяет формат ошибки при отсутствии заданного текста в текущем URL-адресе.
    public static final String URL_NOT_CONTAINS_TEXT = "Текущий url [%s] не содержит в себе [%s]"
}
```