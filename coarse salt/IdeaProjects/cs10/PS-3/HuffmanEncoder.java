//import java.io.*;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.PriorityQueue;
//import java.util.Set;
//
//public class HuffmanEncoder implements Huffman{
//    @Override
//    public Map<Character, Long> countFrequencies(String pathName) throws IOException {
//        Map<Character, Long> frequency = new HashMap<Character,Long>(); //count of certain letters
//        BufferedReader input = new BufferedReader(new FileReader(pathName));
//        try{
//            int cInt = input.read();
//            while(cInt != -1){
//                char key = (char) cInt;
//
//                if (frequency.containsKey(key)){
//                    long temp = frequency.get(key);
//                    frequency.put(key,temp+1);
//                }
//                else {
//                    frequency.put(key, (long) 1);
//                }
//
//                cInt = input.read(); //changed, never set input.read to anything
//            }
//        }
//        finally{
//            input.close();
//        }
//
//        return frequency; // changed to return map created
//    }
//
//
//    /**
//     * count frequencies and throw into priority queue
//     * pop two things off queue
//     * calc total freq
//     * create new node with total freq as value and no other charachter
//     * two trees that you pop are L and R children
//     * keep doing this until PQ has 1 element, then return that element
//     * @param frequencies a map of Characters with their frequency counts from countFrequencies
//     * @return
//     */
//
//    @Override
//    public BinaryTree<CodeTreeElement> makeCodeTree(Map<Character, Long> frequencies) {
//        PriorityQueue<BinaryTree<CodeTreeElement>> transfer = new PriorityQueue<>(new TreeComparator());
//
//        for (Character key : frequencies.keySet()) {
//            Long value = frequencies.get(key);
//            CodeTreeElement add = new CodeTreeElement(value, key);
//            BinaryTree<CodeTreeElement> tree = new BinaryTree<CodeTreeElement>(add);
//            transfer.add(tree);
//        }
//
//        while (transfer.size() > 1){
//            BinaryTree t1 = transfer.remove();
//            BinaryTree t2 = transfer.remove();
//            CodeTreeElement c1 = (CodeTreeElement) t1.getData();
//            CodeTreeElement c2 = (CodeTreeElement) t2.getData();
//            Long sum  = c1.getFrequency() + c2.getFrequency();
//
//            BinaryTree<CodeTreeElement> combine = new BinaryTree<>(new CodeTreeElement(sum, null));
//            combine.setLeft(t1);
//            combine.setRight(t2);
//            transfer.add(combine);
//        }
//        if (transfer.size() == 1){
//            BinaryTree t1 = transfer.remove();
//            CodeTreeElement c1 = (CodeTreeElement) t1.getData();
//            Long cast = c1.getFrequency();
//            BinaryTree<CodeTreeElement> combine = new BinaryTree<>(new CodeTreeElement(cast, null));
//            combine.setLeft(t1);
//            transfer.add(combine);
//        }
//
//        return transfer.peek();
//    }
//
//    @Override
//    public Map<Character, String> computeCodes(BinaryTree<CodeTreeElement> codeTree) {
//        Map<Character,String> codeWords = new HashMap<>();
//        helper(codeWords, codeTree, "");
//        return codeWords;
//    }
//
//
//    public void helper (Map<Character,String> codeWords, BinaryTree<CodeTreeElement> codeTree, String path){
//        if (codeTree == null){
//            return;
//        }
//        if (codeTree.isLeaf()){ //base case
//            CodeTreeElement got = codeTree.getData();
//            Character it = got.getChar();
//            codeWords.put(it, path);
//            return;
//        }
//
//        helper(codeWords, codeTree.getLeft(), path + "0"); //recursive calls
//        helper(codeWords, codeTree.getRight(), path + "1");
//    }
//
//
//    @Override
//    public void compressFile(Map<Character, String> codeMap, String pathName, String compressedPathName) throws IOException {
//        BufferedReader input = new BufferedReader(new FileReader(pathName));
//        BufferedBitWriter bitOutput = new BufferedBitWriter(compressedPathName);
//
//        try{
//            int cInt = input.read();
//            while(cInt != -1) {
//                char key = (char) cInt;
//                String value = codeMap.get(key);
//                for (char i : value.toCharArray()) {
//                    bitOutput.writeBit(i == '1');
//                }
//                cInt = input.read();
//            }
//        }
//
//        finally{
//            input.close();
//            bitOutput.close();
//        }
//    }
//
//
//    @Override
//    public void decompressFile(String compressedPathName, String decompressedPathName, BinaryTree<CodeTreeElement> codeTree) throws IOException {
//        BufferedBitReader bitInput = new BufferedBitReader(compressedPathName);
//        BufferedWriter output = new BufferedWriter(new FileWriter(decompressedPathName));
//
//
//        while (bitInput.hasNext()) {
//            boolean bit = bitInput.readBit();
//
//                //if 0, move to left
//                //if 1, move to right
//                //move until leaf node
//                //if leaf node, get charachter
//                //write it to new file "output"
//
//
//        }
//
//
//    }
//
//    public static void main(String[] args) throws IOException {
//        String name = "USConstitution.txt";
//        String makeNew = "compress.txt";
//
//        HuffmanEncoder hi = new HuffmanEncoder();
//        try{
//          System.out.println(hi.countFrequencies(name));
//          System.out.println(hi.makeCodeTree(hi.countFrequencies(name)));
//          System.out.println(hi.computeCodes((hi.makeCodeTree(hi.countFrequencies(name)))));
//          hi.compressFile(hi.computeCodes(hi.makeCodeTree(hi.countFrequencies(name))), name, makeNew);
//        }
//        catch(Exception e){
//            System.out.println("Exception: " + e);
//        }
//
//
//
//
//
//
//
//    }
//}
