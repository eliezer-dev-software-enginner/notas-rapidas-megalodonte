# Notas Rápidas

Megalodonte Android sample application for keeping notes on one device. It uses
native Megalodonte components rendered by the Android bridge and targets
Android 15 (API 35).

## Behavior

- Create, open, and delete local notes.
- Titles and bodies persist on the device with Android `SharedPreferences`.
- A note needs both a title and a body to save.

The Java host registers `/notes` and `/editor` with Megalodonte's
`AndroidRouter`. Tap **Nova nota** to open the editor; **Salvar** returns to the
list. Enter a note number and tap **Abrir nota** to edit it, or **Excluir nota**
to delete it. The editor's **Voltar** button and Android Back return to the list.

## Build and run

This project requires JDK 17, Android SDK Platform 35, and local checkouts of the
Megalodonte Android framework and its required libraries as configured in
[`settings.gradle.kts`](settings.gradle.kts).

From the project root:

```sh
./gradlew :app:assembleDebug :app:lintDebug :app:check
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## License

This project is licensed under the [MIT License](LICENSE).
