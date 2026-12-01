package megalodonte.app.notas_rapidas;

import megalodonte.application.AndroidRouter;
import megalodonte.base.components.Component;
import megalodonte.base.components.ScreenComponent;
import megalodonte.base.state.State;
import megalodonte.components.Button;
import megalodonte.components.Scroll;
import megalodonte.components.Text;
import megalodonte.components.inputs.Input;
import megalodonte.components.inputs.TextAreaInput;
import megalodonte.components.layout_components.Column;
import megalodonte.props.ButtonProps;
import megalodonte.props.ColumnProps;
import megalodonte.props.InputProps;
import megalodonte.props.TextProps;
import org.json.JSONException;
import org.json.JSONObject;

public final class NoteEditorScreen implements ScreenComponent {
    private final MainActivity app;
    private final AndroidRouter router;
    private final State<String> title;
    private final State<String> body;
    private final State<String> status = State.of("");

    public NoteEditorScreen(MainActivity app, AndroidRouter router) {
        this.app = app;
        this.router = router;
        String initialTitle = "";
        String initialBody = "";
        if (app.editing() >= 0) {
            JSONObject note = app.notes().optJSONObject(app.editing());
            if (note != null) {
                initialTitle = note.optString("title");
                initialBody = note.optString("body");
            }
        }
        this.title = State.of(initialTitle);
        this.body = State.of(initialBody);
    }

    @Override public Component render() {
        return new Scroll(new Column(new ColumnProps().paddingAll(20).spacingOf(12).fillWidth()).children(
                new Text("Editor de nota", new TextProps().fontSize(28)),
                new Input(title, new InputProps().placeHolder("Título")),
                new TextAreaInput(body, new InputProps().placeHolder("Escreva sua nota").height(120)),
                new Button("Salvar", new ButtonProps().fillWidth()).onClick(this::save),
                new Button("Voltar", new ButtonProps().fillWidth()).onClick(router::back),
                new Text(status)));
    }

    private void save() {
        String noteTitle = title.get().trim();
        String noteBody = body.get().trim();
        if (noteTitle.isEmpty() || noteBody.isEmpty()) { status.set("Informe título e conteúdo."); return; }
        try {
            app.save(new JSONObject().put("title", noteTitle).put("body", noteBody));
        } catch (JSONException error) { throw new IllegalStateException(error); }
        router.back();
    }
}
