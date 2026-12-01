package megalodonte.app.notas_rapidas;

import megalodonte.android.bridge.MegalodonteActivity;
import megalodonte.application.AndroidRouter;
import megalodonte.application.MegalodonteApp;
import megalodonte.base.theme.ThemeManager;
import megalodonte.theme.DefaultTheme;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class MainActivity extends MegalodonteActivity {
    private JSONArray notes;
    private AndroidRouter router;
    private int editing = -1;

    @Override protected void main() {
        try { notes = new JSONArray(getPreferences(0).getString("notes", "[]")); }
        catch (JSONException error) { throw new IllegalStateException(error); }
        ThemeManager.setTheme(new DefaultTheme());
        MegalodonteApp.run(context -> {
            router = new AndroidRouter(context)
                    .route("/notes", () -> new NotesListScreen(this, router))
                    .route("/editor", () -> new NoteEditorScreen(this, router));
            router.start("/notes");
        });
    }

    JSONArray notes() { return notes; }

    int editing() { return editing; }

    void startNew() { editing = -1; }

    void edit(int index) { editing = index; }

    void save(JSONObject note) {
        try {
            if (editing < 0) notes.put(note); else notes.put(editing, note);
        } catch (JSONException error) { throw new IllegalStateException(error); }
        persist();
    }

    void delete(int index) {
        notes.remove(index);
        persist();
    }

    String summary() {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < notes.length(); i++)
            text.append(i + 1).append(". ").append(notes.optJSONObject(i).optString("title")).append('\n');
        return text.isEmpty() ? "Nenhuma nota ainda." : text.toString();
    }

    private void persist() { getPreferences(0).edit().putString("notes", notes.toString()).apply(); }

    @Override public void onBackPressed() {
        if (router == null || !router.back()) super.onBackPressed();
    }
}
