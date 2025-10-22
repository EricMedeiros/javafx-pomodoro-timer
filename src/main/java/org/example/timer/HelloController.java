package org.example.timer;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.util.Duration;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;


public class HelloController {
    @FXML
    private Label welcomeText;  //label de texto do tempo
    @FXML
    public Spinner<Integer> Horas;   // Spinner de Horas
    @FXML
    public Spinner<Integer> Minutos;  // Spinner de Minutos
    @FXML
    public Spinner<Integer> Segundos; // Spinner de Segundos
    @FXML
    private Timeline timeline;
    private LocalTime time;
    private Clip tickingClip;

    @FXML
    protected void onHelloButtonClick() { //função executada pelo botão start
        if(timeline.getStatus() != Animation.Status.RUNNING) {
            time = LocalTime.of(Horas.getValue(), Minutos.getValue(), Segundos.getValue());

            updateLabel();
            tickingSound();
            timeline.play();

        }
    }

    @FXML
    protected void onResetButtonClick() {
        timeline.stop(); // Apenas para a timeline. Ela pode ser iniciada de novo!
        stopTickingSound();
        welcomeText.setText("TIMER - POMODORO");
    }

    @FXML
    public void initialize() {
        Horas.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 0, 1)
        );

        Minutos.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0, 1)
        );

        Segundos.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0, 1)
        );

        setupTimeline();
    }

    private void setupTimeline(){
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event ->{
                    // O código que vai rodar a cada segundo vem aqui.

                    time = time.minusSeconds(1);
                    updateLabel();

                    if(time.equals(LocalTime.MIDNIGHT)){
                        timeline.stop();
                        stopTickingSound();
                        welcomeText.setText("Tempo acabou");
                    }
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    private void updateLabel(){
        String h = (time.getHour() > 9 ? "" : "0") + time.getHour();
        String m = (time.getMinute() > 9 ? "" : "0") + time.getMinute();
        String s = (time.getSecond() > 9 ? "" : "0") + time.getSecond();
        welcomeText.setText("Timer: " + h + ":" + m + ":" + s);
    }

    private void tickingSound(){
        if(tickingClip != null && tickingClip.isRunning()){
            return;
        }
        try {
            File audioFile = new File("C:\\Users\\ericpc\\Desktop\\Java\\Timer\\src\\main\\java\\org\\example\\timer\\quartz-kitchen-clock-ticking-60-seconds-253100.wav");
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);

            tickingClip = (Clip) AudioSystem.getLine(new DataLine.Info(Clip.class, audioStream.getFormat()));

            tickingClip.open(audioStream);

            tickingClip.loop(Clip.LOOP_CONTINUOUSLY);

        }catch (UnsupportedAudioFileException | IOException | LineUnavailableException e){
            e.printStackTrace();
            welcomeText.setText("Erro ao tocar áudio");
        }
    }

    private void stopTickingSound(){
        if(tickingClip != null && tickingClip.isRunning()){
            tickingClip.stop();
            tickingClip.close();
        }
    }

}