package game;

import java.net.URL;
import javax.sound.sampled.*;

public class Sound {
    private Clip clip;
    private URL[] soundURL = new URL[5];

    public Sound() {
        // กำหนดตำแหน่งไฟล์เสียง
        soundURL[0] = getClass().getResource("/resources/bgm.wav");
        soundURL[1] = getClass().getResource("/resources/jump.wav");
        soundURL[2] = getClass().getResource("/resources/hit.wav");
        soundURL[3] = getClass().getResource("/resources/gameover.wav");
    }

    public void setFile(int i) {
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
        } catch (Exception e) {
            System.err.println("Sound Error: " + e.getMessage());
        }
    }

    public void play() {
        if (clip != null) {
            clip.setFramePosition(0); // เล่นจากจุดเริ่มต้นเสมอ
            clip.start();
        }
    }

    public void loop() {
        if (clip != null) clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop() {
        if (clip != null) clip.stop();
    }
}