# Шестиугольные шахматы Глинского

Реализация игрового движка для шестиугольных шахмат Глинского на Java.

## Запуск

```bash
# Установить библиотеку
cd backend
mvn clean install

# Запустить демо
cd ../chess-demo
mvn compile exec:java -Dexec.mainClass="ru.cs.vsu.oop.task2.demo.ChessDemo"
```

Или используйте скрипт:
```bash
cd chess-demo
./run.sh
```

## Как играть

После запуска введите команды:

- **Ход**: `q1 r1 q2 r2` (например: `0 -4 0 -3`)
- **Возможные ходы**: `moves q r` (например: `moves 0 -4`)
- **Справка**: `help`
- **Выход**: `exit`

### Примеры первых ходов:

```
moves 0 -4
0 -4 0 -3
moves 0 4
0 4 0 3
```

## Тесты

```bash
cd backend
mvn test
```

