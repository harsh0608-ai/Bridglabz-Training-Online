class Server {
    int id;
    String type;
    double cost;

    Server(int id, String type, double cost) {
        this.id = id;
        this.type = type;
        this.cost = cost;
    }
}

public class ServerRack {
    public static void main(String[] args) {

        Server[] rack = {
                new Server(102, "Compute", 5.00),
                new Server(108, "Storage", 3.00),
                new Server(204, "Graphics", 22.00),
                new Server(215, "Compute", 5.00),
                new Server(310, "Graphics", 22.00)
        };

        int compute = 0, storage = 0, graphics = 0;
        double totalCost = 0;

        for (Server s : rack) {

            if (s.type.equals("Compute")) {
                compute++;
            } else if (s.type.equals("Storage")) {
                storage++;
            } else if (s.type.equals("Graphics")) {
                graphics++;
            }

            totalCost += s.cost;
        }

        System.out.println(String.format(
                "Rack Summary -> Compute: %d | Storage: %d | Graphics: %d | Hourly Cost: Rs %.2f",
                compute, storage, graphics, totalCost));


        int target = 204;
        int low = 0;
        int high = rack.length - 1;
        int index = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (rack[mid].id == target) {
                index = mid;
                break;
            } else if (rack[mid].id < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (index != -1) {
            System.out.println(String.format(
                    "Lookup Machine %d: %s Server -> Rs %.2f/hr",
                    target, rack[index].type, rack[index].cost));
        } else {
            System.out.println("Machine not found");
        }
    }
}