import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import javafx.scene.layout.VBox;

public class QuranController {
    @FXML
    private VBox surahBox;
    private final String[] surahNames = {
            "الفاتحة", "البقرة", "آل عمران", "النساء", "المائدة", "الأنعام", "الأعراف", "الأنفال", "التوبة", "يونس",
            "هود", "يوسف", "الرعد", "إبراهيم", "الحجر", "النحل", "الإسراء", "الكهف", "مريم", "طه", "الأنبياء", "الحج",
            "المؤمنون", "النور",
            "الفرقان", "الشعراء", "النمل", "القصص", "العنكبوت", "الروم", "لقمان", "السجدة", "الأحزاب", "سبأ", "فاطر",
            "يس",
            "الصافات", "ص", "الزمر", "غافر", "فصلت", "الشورى", "الزخرف", "الدخان", "الجاثية", "الأحقاف", "محمد",
            "الفتح", "الحجرات", "ق",
            "الذاريات", "الطور", "النجم", "القمر", "الرحمن", "الواقعة", "الحديد", "المجادلة", "الحشر", "الممتحنة",
            "الصف", "الجمعة", "المنافقون",
            "التغابن", "الطلاق", "التحريم", "الملك", "القلم", "الحاقة", "المعارج", "نوح", "الجن", "المزمل", "المدثر",
            "القيامة",
            "الإنسان", "المرسلات", "النبأ", "النازعات", "عبس", "التكوير", "الانفطار", "المطففين", "الانشقاق", "البروج",
            "الطارق", "الأعلى", "الغاشية", "الفجر",
            "البلد", "الشمس", "الليل", "الضحى", "الشرح", "التين", "العلق", "القدر", "البينة", "الزلزلة", "العاديات",
            "القارعة", "التكاثر", "العصر", "الهمزة", "الفيل", "قريش", "الماعون", "الكوثر", "الكافرون", "النصر", "المسد",
            "الإخلاص",
            "الفلق", "الناس"
    };

    // show the button
    
    public void initialize() {

        for (int i = 0; i < surahNames.length; i++) {

            int surahNumber = i + 1;

            Button btn = new Button("سورة " + surahNames[i]);

            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setPrefHeight(60);
            btn.getStyleClass().add("quran-button");

            btn.setOnAction(e -> openSurah(surahNumber, surahNames[surahNumber - 1]));

            surahBox.getChildren().add(btn);
        }
    }

    // open view by the surah

    private void openSurah(int surahNumber, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("surah_view.fxml"));
            Scene scene = new Scene(loader.load(), 1200, 800);
            String audioUrl = "https://cdn.islamic.network/quran/audio-surah/128/ar.abdulbasitmurattal/"
                    + surahNumber + ".mp3";

            QuranSurahController controller = loader.getController();
            if (controller != null) {
                controller.initData(surahNumber, audioUrl);
            }

            Stage stage = (Stage) surahBox.getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle(title);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
