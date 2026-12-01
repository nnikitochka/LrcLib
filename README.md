LrcLib - библиотека для чтения и записи файлов `.lrc` с синхронизированными текстами песен. Требуется Java 21 или новее.

Библиотека поддерживает один таймкод на строку в форматах `[mm:ss]`, `[mm:ss.xx]` и `[mm:ss.xxx]`. Время каждой строки доступно в миллисекундах. Заголовок, исполнитель и смещение `offset` доступны отдельно в метаданных.

---

## Подключение

Добавьте репозиторий JitPack и зависимость в `build.gradle.kts` вашего проекта.

```kotlin
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.nnikitochka:LrcLib:TAG")
}
```

Замените `TAG` на тег нужного [релиза на GitHub](https://github.com/nnikitochka/LrcLib/releases).

---

## Пример

```kotlin
import su.nnedition.lrclib.LyricFile
import java.io.File

val lyrics = LyricFile.load(File("track.lrc"))

for (line in lyrics.lyric) {
    println("${line.timing} мс — ${line.text}")
}

lyrics.save(File("track-copy.lrc"))
```
