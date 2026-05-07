import javax.swing.JTextArea;

public class ThreadRunner extends Thread {
    private Runner runner;
    private JTextArea area;

    public ThreadRunner(Runner runner, JTextArea area) {
        this.runner = runner;
        this.area = area;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(runner.getSpeed() * 1000);
            area.append(runner.getName() + " - Tiempo: " + runner.getSpeed() + " segundos\n");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

