package ElectionAlgo;

public class ElectionAlgorithm {

    class Process {
        int id;
        boolean active;

        Process(int id) {
            this.id = id;
            this.active = true;
        }
    }

    int totalProcess;
    Process[] process;

    public ElectionAlgorithm() {
    }

    public void initialize() {
        System.out.println("No of processes: 5");

        totalProcess = 5;
        process = new Process[totalProcess];

        int i = 0;
        while (i < process.length) {
            process[i] = new Process(i);
            i++;
        }
    }

    public void election() {

        System.out.println(
                "Process no " + process[findMaximum()].id + " fails");

        process[findMaximum()].active = false;

        System.out.println("Election initiated by 2");

        int initiatedProcess = 2;

        int old = initiatedProcess;
        int next = old + 1;

        while (true) {

            if (process[next].active) {

                System.out.println(
                        "Process " + process[old].id +
                                " passes Election(" + process[old].id +
                                ") to " + process[next].id);

                old = next;
            }

            next = (next + 1) % totalProcess;

            if (next == initiatedProcess) {
                break;
            }
        }

        System.out.println(
                "Process " + process[findMaximum()].id +
                        " becomes coordinator");

        int coordinator = process[findMaximum()].id;

        old = coordinator;
        next = (old + 1) % totalProcess;

        while (true) {

            if (process[next].active) {

                System.out.println(
                        "Process " + process[old].id +
                                " passes Coordinator(" + coordinator +
                                ") message to process " +
                                process[next].id);

                old = next;
            }

            next = (next + 1) % totalProcess;

            if (next == coordinator) {
                System.out.println("End of Election");
                break;
            }
        }
    }

    public int findMaximum() {

        int index = 0;
        int maxId = -9999;

        int i = 0;

        while (i < process.length) {

            if (process[i].active && process[i].id > maxId) {
                maxId = process[i].id;
                index = i;
            }

            i++;
        }

        return index;
    }

    public static void main(String[] args) {

        ElectionAlgorithm object = new ElectionAlgorithm();

        object.initialize();

        object.election();
    }
}
