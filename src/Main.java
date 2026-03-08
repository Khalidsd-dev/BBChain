import java.util.ArrayList;
import java.util.Arrays;
import com.google.gson.GsonBuilder;

public class Main {

    public static ArrayList<Block> blockchain= new ArrayList<Block>();
    public static int difficulty = 7;  // recommecnded value is 4 - 6, more than 6 you need heavy computational power

    public static void main(String[] args) {
        print("BlockChain - Lets get to Mining: \n");

        // ADD our block to the blockchain ArrayList
        blockchain.add(new Block("Hi my first block", "0"));
        print("Trying to Min block 1... ");
        blockchain.get(0).mineBlock(difficulty);


        blockchain.add(new Block("The US are wageging war", blockchain.get(blockchain.size() - 1).hash));
        print("Trying to Mine Block 2.... ");
        blockchain.get(1).mineBlock(difficulty);


        blockchain.add(new Block("Hey you turd", blockchain.get(blockchain.size() - 1).hash));
        print("Trying to Mine block 3... ");
        blockchain.get(2).mineBlock(difficulty);

        print("\nBlockchain is Valid: " + isChainValid());

        String blockchainJson = new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
        print("\nThe Block Chain: ");
        print(blockchainJson);
    }

    public static boolean isChainValid() {
        Block currentBlock;
        Block previousBlock;
        String hashTarget = new String(new char[difficulty]).replace('\0', '0');
        // loop through blockchain to check hashes:
        for (int i = 1; i < blockchain.size(); i++) {
            currentBlock = blockchain.get(i);
            previousBlock = blockchain.get(i - 1);

            // Compare registered hash and calculated hash
            if (!currentBlock.hash.equals(currentBlock.calculateHash())) {
                print("Current Hashes not equal");
                return false;
            }

            // Compare previous hash and registered previous hash
            if (!previousBlock.hash.equals(currentBlock.previousHash)) {
                print("Previous Hashes not Found");
                return false;
            }
        }
        return true;
    }

    public static void print(String message) {
        System.out.println(message);
    }
}