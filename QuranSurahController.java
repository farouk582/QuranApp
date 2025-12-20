import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.text.TextFlow;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.event.ActionEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.*;

public class QuranSurahController {

    @FXML
    private TextFlow textFlow;

    @FXML
    private Button backButton;

    @FXML
    private Button playButton;

    private MediaPlayer mediaPlayer;
    private String audioUrl;
    private int surahNumber;

    private static final String BASMALA = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ";

    public void initData(int surahNumber, String audioUrl) {
        this.surahNumber = surahNumber;
        this.audioUrl = audioUrl;

        new Thread(this::loadSurahSafe).start();

        setupAudio();
    }

    // safe load
    private void loadSurahSafe() {
        try {

            // url of surah

            HttpClient client = HttpClient.newHttpClient();
            String url = "https://api.alquran.cloud/v1/surah/" + surahNumber + "/ar.asad";
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                showError("فشل تحميل السورة");
                return;
            }

            JsonObject dataObject = JsonParser.parseString(response.body()).getAsJsonObject().getAsJsonObject("data");
            String surahNameArabic = dataObject.get("name").getAsString();
            JsonArray verses = dataObject.getAsJsonArray("ayahs");

            Platform.runLater(() -> renderSurah(surahNameArabic, verses));

        } catch (Exception e) {
            showError("خطأ في الاتصال بالإنترنت");
        }
    }

    // show the view
    private void renderSurah(String surahNameArabic, JsonArray verses) {
        textFlow.getChildren().clear();

        Text surahTitle = new Text(surahNameArabic + "\n");
        surahTitle.setFont(Font.font("Traditional Arabic", 34));
        surahTitle.setStyle("-fx-fill: #412e17ff;     -fx-font-weight: 500;");
        textFlow.getChildren().add(surahTitle);

        for (JsonElement v : verses) {
            JsonObject ayah = v.getAsJsonObject();
            String text = ayah.get("text").getAsString();
            int ayahNumber = ayah.get("numberInSurah").getAsInt();

            // handale the basmala
            if (ayahNumber == 1 && surahNumber != 1 && surahNumber != 9
                    && text.startsWith(BASMALA)) {

                Text basmalaText = new Text(BASMALA + "\n");
                basmalaText.setFont(Font.font("Traditional Arabic", 30));
                basmalaText.setStyle("-fx-fill: #664720ff;");
                textFlow.getChildren().add(basmalaText);

                text = text.substring(BASMALA.length()).trim();
            }

            Text ayahText = new Text(text + " ");
            ayahText.setFont(Font.font("Traditional Arabic", 26));
            ayahText.setStyle("-fx-fill: #664720ff ;");

            Text ayahNum = new Text("﴿" + ayahNumber + "﴾ ");
            ayahNum.setFont(Font.font("Traditional Arabic", 20));
            ayahNum.setStyle("-fx-fill: #8b6b3dff;");

            textFlow.getChildren().addAll(ayahText, ayahNum);
        }
    }

    private void showError(String msg) {
        Platform.runLater(() -> {
            textFlow.getChildren().clear();
            textFlow.getChildren().add(new Text(msg));
        });
    }

    // control of audio
    private void setupAudio() {
        if (audioUrl != null && !audioUrl.isEmpty()) {
            Media media = new Media(audioUrl);
            mediaPlayer = new MediaPlayer(media);

            playButton.setOnAction(e -> {
                if (mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
                    mediaPlayer.pause();
                    playButton.setText("▶ تشغيل");
                } else {
                    mediaPlayer.play();
                    playButton.setText("⏸ إيقاف");
                }
            });
        } else {
            playButton.setDisable(true);
        }
    }

    @FXML
    private void goBack(ActionEvent event) {
        try {
            if (mediaPlayer.getStatus() == MediaPlayer.Status.PLAYING) {
                mediaPlayer.pause();
            }
            FXMLLoader loader = new FXMLLoader(getClass().getResource("quran.fxml"));

            Scene scene = new Scene(loader.load(), 900, 600);
            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle("القرآن الكريم");

        } catch (Exception err) {
            err.printStackTrace();
        }
    }
}
