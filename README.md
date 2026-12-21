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

## Aviso de Propriedade Intelectual e Restrições de Uso

Este software é protegido por direitos de propriedade intelectual. Sua utilização
não implica a transferência de quaisquer direitos sobre seu código-fonte,
arquitetura, identidade visual, funcionalidades ou demais materiais que o compõem.

Salvo mediante autorização expressa do autor ou nas hipóteses permitidas pela
legislação aplicável, é estritamente proibido:

- Realizar engenharia reversa, descompilação ou desmontagem do software;
- Extrair, modificar ou reproduzir seu código-fonte indevidamente;
- Replicar, copiar, clonar ou distribuir, total ou parcialmente, seus materiais proprietários;
- Remover, alterar ou ocultar os créditos de autoria e avisos de propriedade intelectual;
- Apropriar-se de seus materiais ou reivindicar indevidamente a autoria sobre eles.

Qualquer reprodução ou utilização autorizada deverá preservar os devidos créditos
ao autor original. A simples atribuição de autoria não substitui a necessidade
de autorização prévia.

O descumprimento destas disposições poderá resultar nas medidas legais cabíveis.

### Autoria e Créditos

**Autor e desenvolvedor:** Eliezer Assunção de Paulo

**GitHub:** [eliezer-dev-software-enginner](https://github.com/eliezer-dev-software-enginner)

---

© 2026 Eliezer Assunção de Paulo. Todos os direitos reservados.
