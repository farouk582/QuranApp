import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;

public class QuranController {

    // send the surah to function call view

    @FXML
    private void openFatiha(MouseEvent event) {
        openPage("surah_view.fxml", 1, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/1.mp3",
                "سورة الفاتحة", event);
    }

    @FXML
    private void openBaqarah(MouseEvent event) {
        openPage("surah_view.fxml", 2, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/2.mp3",
                "سورة البقرة", event);
    }

    @FXML
    private void openOmran(MouseEvent event) {
        openPage("surah_view.fxml", 3, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/3.mp3",
                "سورة ال عمران", event);
    }

    @FXML
    private void openAlnisa(MouseEvent event) {
        openPage("surah_view.fxml", 4, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/4.mp3",
                "سورة النساء", event);
    }

    @FXML
    private void openAlMaidah(MouseEvent event) {
        openPage("surah_view.fxml", 5, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/5.mp3",
                "سورة المائده", event);
    }

    @FXML
    private void openAlAnam(MouseEvent event) {
        openPage("surah_view.fxml", 6, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/6.mp3",
                "سورة الأنعام", event);
    }

    @FXML
    private void openAlAraf(MouseEvent event) {
        openPage("surah_view.fxml", 7, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/7.mp3",
                "سورة الاعراف", event);
    }

    @FXML
    private void openAlAnfal(MouseEvent event) {
        openPage("surah_view.fxml", 8, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/8.mp3",
                "سورة الانفال", event);
    }

    @FXML
    private void openAtTawbah(MouseEvent event) {
        openPage("surah_view.fxml", 9, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/9.mp3",
                "سورة التوبة", event);
    }

    @FXML
    private void openYunus(MouseEvent event) {
        openPage("surah_view.fxml", 10, "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/10.mp3",
                "سورة يونس", event);
    }

    // open view by the surah

    private void openPage(String fxml, int surahNumber, String audioUrl, String title, MouseEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Scene scene = new Scene(loader.load(), 1200, 800);

            QuranSurahController controller = loader.getController();
            if (controller != null) {
                controller.initData(surahNumber, audioUrl);
            }

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle(title);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
