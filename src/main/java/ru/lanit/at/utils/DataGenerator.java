```python
import random
import string
from typing import List

def generate_value_by_mask(mask: str, russian_letters: List[str] = None) -> str:
    """
    Генерирует набор символов по маске. 'R' — случайная русская буква,
    'D' — цифра от 0 до 9, 'E' — латинская буква в верхнем регистре, любой другой символ возвращается без изменений.

    :param mask: шаблон строки для генерации
    :type mask: str
    :param russian_letters: набор русских букв, которые можно использовать вместо 'R'
    :type russian_letters: list of chars or None
    :return: генерируемая строка
    :rtype: str
    """
    if not russian_letters:
        russian_letters = [chr(code) for code in range(1040, 1103)]
        
    result = []
    
    for symbol in mask:
        if symbol == 'R':
            result.append(random.choice(russian_letters))
        elif symbol == 'D':
            result.append(str(random.randint(0, 9)))
        elif symbol == 'E':
            result.append(random.choice(string.ascii_uppercase))
        else:
            result.append(symbol)
            
    return "".join(result)
