import java.util.*;

class TV {
    private boolean on;
    private int channel;

    public void on() {
        on = true;
        System.out.println("TV is ON");
    }

    public void off() {
        on = false;
        System.out.println("TV is OFF");
    }

    public void setChannel(int channel) {
        if (on) {
            this.channel = channel;
            System.out.println("TV channel set to " + channel);
        } else {
            System.out.println("Turn on the TV first");
        }
    }

    public void setInput(String input) {
        if (on) {
            System.out.println("TV input set to " + input);
        } else {
            System.out.println("Turn on the TV first");
        }
    }
}

class AudioSystem {
    private boolean on;
    private int volume = 10;

    public void on() {
        on = true;
        System.out.println("Audio system is ON");
    }

    public void off() {
        on = false;
        System.out.println("Audio system is OFF");
    }

    public void setVolume(int volume) {
        if (on) {
            this.volume = volume;
            System.out.println("Audio volume set to " + volume);
        } else {
            System.out.println("Turn on the audio system first");
        }
    }

    public void increaseVolume() {
        if (on) {
            volume++;
            System.out.println("Audio volume increased to " + volume);
        } else {
            System.out.println("Turn on the audio system first");
        }
    }

    public void decreaseVolume() {
        if (on) {
            volume--;
            System.out.println("Audio volume decreased to " + volume);
        } else {
            System.out.println("Turn on the audio system first");
        }
    }
}

class DVDPlayer {
    private boolean on;
    private String currentMovie;

    public void on() {
        on = true;
        System.out.println("DVD player is ON");
    }

    public void off() {
        on = false;
        System.out.println("DVD player is OFF");
    }

    public void play(String movie) {
        if (on) {
            currentMovie = movie;
            System.out.println("Playing DVD: " + movie);
        } else {
            System.out.println("Turn on the DVD player first");
        }
    }

    public void pause() {
        if (on && currentMovie != null) {
            System.out.println("DVD paused: " + currentMovie);
        } else {
            System.out.println("No movie is playing");
        }
    }

    public void stop() {
        if (on && currentMovie != null) {
            System.out.println("DVD stopped: " + currentMovie);
            currentMovie = null;
        } else {
            System.out.println("No movie is playing");
        }
    }
}

class GameConsole {
    private boolean on;

    public void on() {
        on = true;
        System.out.println("Game console is ON");
    }

    public void off() {
        on = false;
        System.out.println("Game console is OFF");
    }

    public void startGame(String game) {
        if (on) {
            System.out.println("Starting game: " + game);
        } else {
            System.out.println("Turn on the game console first");
        }
    }
}

class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audioSystem;
    private DVDPlayer dvdPlayer;
    private GameConsole gameConsole;

    public HomeTheaterFacade(TV tv, AudioSystem audioSystem, DVDPlayer dvdPlayer, GameConsole gameConsole) {
        this.tv = tv;
        this.audioSystem = audioSystem;
        this.dvdPlayer = dvdPlayer;
        this.gameConsole = gameConsole;
    }

    public void watchMovie(String movie) {
        System.out.println("\n=== Watch Movie ===");
        tv.on();
        tv.setInput("DVD");
        audioSystem.on();
        audioSystem.setVolume(15);
        dvdPlayer.on();
        dvdPlayer.play(movie);
    }

    public void playGame(String game) {
        System.out.println("\n=== Play Game ===");
        tv.on();
        tv.setInput("Game Console");
        audioSystem.on();
        audioSystem.setVolume(12);
        gameConsole.on();
        gameConsole.startGame(game);
    }

    public void listenToMusic() {
        System.out.println("\n=== Listen To Music ===");
        tv.on();
        tv.setInput("Audio");
        audioSystem.on();
        audioSystem.setVolume(20);
    }

    public void volumeUp() {
        audioSystem.increaseVolume();
    }

    public void volumeDown() {
        audioSystem.decreaseVolume();
    }

    public void systemOff() {
        System.out.println("\n=== Turn Off System ===");
        dvdPlayer.stop();
        dvdPlayer.off();
        gameConsole.off();
        audioSystem.off();
        tv.off();
    }
}

abstract class FileSystemComponent {
    protected String name;

    public FileSystemComponent(String name) {
        this.name = name;
    }

    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("Cannot add to this component");
    }

    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("Cannot remove from this component");
    }

    public abstract void display(String indent);
    public abstract int getSize();
}

class FileItem extends FileSystemComponent {
    private int size;

    public FileItem(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "File: " + name + " (" + size + " KB)");
    }

    @Override
    public int getSize() {
        return size;
    }
}

class Directory extends FileSystemComponent {
    private List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) {
        super(name);
    }

    @Override
    public void add(FileSystemComponent component) {
        if (children.contains(component)) {
            System.out.println("Component \"" + component.name + "\" already exists in directory \"" + name + "\"");
        } else {
            children.add(component);
            System.out.println("Added \"" + component.name + "\" to directory \"" + name + "\"");
        }
    }

    @Override
    public void remove(FileSystemComponent component) {
        if (children.contains(component)) {
            children.remove(component);
            System.out.println("Removed \"" + component.name + "\" from directory \"" + name + "\"");
        } else {
            System.out.println("Component \"" + component.name + "\" not found in directory \"" + name + "\"");
        }
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Directory: " + name + " (" + getSize() + " KB)");
        for (FileSystemComponent component : children) {
            component.display(indent + "    ");
        }
    }

    @Override
    public int getSize() {
        int total = 0;
        for (FileSystemComponent component : children) {
            total += component.getSize();
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("MODULE 09: FACADE AND COMPOSITE");
        System.out.println("======================================");

        System.out.println("\n############### FACADE ###############");

        TV tv = new TV();
        AudioSystem audioSystem = new AudioSystem();
        DVDPlayer dvdPlayer = new DVDPlayer();
        GameConsole gameConsole = new GameConsole();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, audioSystem, dvdPlayer, gameConsole);

        homeTheater.watchMovie("Interstellar");
        homeTheater.volumeUp();
        homeTheater.volumeDown();
        homeTheater.systemOff();

        homeTheater.playGame("FIFA 25");
        homeTheater.systemOff();

        homeTheater.listenToMusic();
        homeTheater.volumeUp();
        homeTheater.systemOff();

        System.out.println("\n############### COMPOSITE ###############");

        Directory root = new Directory("Root");
        Directory documents = new Directory("Documents");
        Directory images = new Directory("Images");
        Directory projects = new Directory("Projects");

        FileItem file1 = new FileItem("resume.pdf", 120);
        FileItem file2 = new FileItem("photo.jpg", 2000);
        FileItem file3 = new FileItem("report.docx", 300);
        FileItem file4 = new FileItem("java_project.zip", 1500);
        FileItem file5 = new FileItem("notes.txt", 50);

        root.add(documents);
        root.add(images);
        documents.add(file1);
        documents.add(file3);
        documents.add(projects);
        projects.add(file4);
        projects.add(file5);
        images.add(file2);

        documents.add(file1);
        images.remove(file3);

        System.out.println("\n=== File System Structure ===");
        root.display("");

        System.out.println("\nTotal size of root: " + root.getSize() + " KB");
        System.out.println("Total size of documents: " + documents.getSize() + " KB");
        System.out.println("Total size of images: " + images.getSize() + " KB");
        System.out.println("Total size of projects: " + projects.getSize() + " KB");
    }
}
