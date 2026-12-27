# Сборка LEGENDS Core 0.3.1

Этот архив содержит исходники и сценарий сборки GitHub Actions, не готовый JAR. Сборка в этой среде не проверена.

1. Создайте пустой приватный репозиторий GitHub.
2. Распакуйте архив. Загрузите содержимое папки LEGENDS_Reborn_Core в корень репозитория, включая скрытую папку .github (файл .github/workflows/build.yml). Не загружайте сам ZIP вместо файлов. Можно использовать GitHub Desktop.
3. Откройте Actions → Build LEGENDS Core → последний запуск. Если требуется, разрешите Actions. При отсутствии запуска нажмите Run workflow.
4. После успешной сборки скачайте artifact legends-reborn-core-0.3.1 внизу страницы запуска. Распакуйте его и возьмите JAR без суффикса sources.
5. Установите Minecraft Java 1.20.1, Fabric Loader и Fabric API 0.92.2+1.20.1. Положите JAR и Fabric API в .minecraft/mods. Запустите профиль Fabric.
6. В мире с командами: /legends choose warrior, /legends skills, /legends ability, затем R. Проверить управление можно в настройках. Для опыта: /legends grantxp <ник> 100 (нужны права).

Если сборка красная, пришлите лог шага Build remapped mod. Сборка не гарантирована: исходники ещё не компилировались в этой среде.
