package megalodonte.app.notas_rapidas;

import megalodonte.application.AndroidRouter;
import megalodonte.base.components.Component;
import megalodonte.base.components.ScreenComponent;
import megalodonte.base.state.State;
import megalodonte.components.Button;
import megalodonte.components.Scroll;
import megalodonte.components.Text;
import megalodonte.components.inputs.Input;
import megalodonte.components.layout_components.Column;
import megalodonte.props.ButtonProps;
import megalodonte.props.ColumnProps;
import megalodonte.props.InputProps;
import megalodonte.props.TextProps;

public final class NotesListScreen implements ScreenComponent {
    private final MainActivity app;
    private final AndroidRouter router;
    private final State<String> number = State.of("");
    private final State<String> notes;
    private final State<String> status = State.of("");

    public NotesListScreen(MainActivity app, AndroidRouter router) {
        this.app = app;
        this.router = router;
        this.notes = State.of(app.summary());
    }

    @Override public Component render() {
        return new Scroll(new Column(new ColumnProps().paddingAll(20).spacingOf(12).fillWidth()).children(
                new Text("Notas Rápidas", new TextProps().fontSize(28)),
                new Text("Suas ideias, salvas neste aparelho."),
                new Button("Nova nota", new ButtonProps().fillWidth()).onClick(() -> {
                    app.startNew();
                    router.navigate("/editor");
                }),
                new Text(notes),
                new Input(number, new InputProps().placeHolder("Número da nota")),
                new Button("Abrir nota", new ButtonProps().fillWidth()).onClick(() -> openOrDelete(false)),
                new Button("Excluir nota", new ButtonProps().fillWidth()).onClick(() -> openOrDelete(true)),
                new Text(status)));
    }

    private void openOrDelete(boolean delete) {
        int index;
        try { index = Integer.parseInt(number.get().trim()) - 1; }
        catch (NumberFormatException error) { status.set("Informe o número da nota."); return; }
        if (index < 0 || index >= app.notes().length()) { status.set("Nota não encontrada."); return; }
        if (delete) {
            app.delete(index);
            notes.set(app.summary());
            status.set("Nota excluída.");
        } else {
            app.edit(index);
            router.navigate("/editor");
        }
    }
}
