//import java.io.*;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.PriorityQueue;
//
///**
// *
// * @author Jane Rathbun Dartmouth CS10 Winter 2026
// * @author Mia Jacobson Dartmouth CS10 Winter 2026
// */
//
//public class HuffmanEncoder implements Huffman{
//    /**
//     * Read file provided in pathName and count how many times each character appears
//     * @param pathName - path to a file to read
//     * @return - Map with a character as a key and the number of times the character appears in the file as value
//     * @throws IOException
//     */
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
//                cInt = input.read();
//            }
//        }
//        finally{
//            input.close();
//        }
//
//        return frequency;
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
//    /**
//     * Computes the code for all characters in the tree and enters them
//     * into a map where the key is a character and the value is the code of 1's and 0's representing
//     * that character.
//     *
//     * @param codeTree the tree for encoding characters produced by makeCodeTree
//     * @return the map from characters to codes
//     */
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
//    /**
//     * Compress the file pathName and store compressed representation in compressedPathName.
//     * @param codeMap - Map of characters to codes produced by computeCodes
//     * @param pathName - File to compress
//     * @param compressedPathName - Store the compressed data in this file
//     * @throws IOException
//     */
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
//    /**
//     * Decompress file compressedPathName and store plain text in decompressedPathName.
//     * @param compressedPathName - file created by compressFile
//     * @param decompressedPathName - store the decompressed text in this file, contents should match the original file before compressFile
//     * @param codeTree - Tree mapping compressed data to characters
//     * @throws IOException
//     */
//    @Override
//    public void decompressFile(String compressedPathName, String decompressedPathName, BinaryTree<CodeTreeElement> codeTree) throws IOException {
//        //empty.txt file
//        if (codeTree == null) {
//            BufferedWriter output = new BufferedWriter(new FileWriter(decompressedPathName));
//            output.close();
//            return;
//        }
//
//        BufferedBitReader bitInput = new BufferedBitReader(compressedPathName);
//        BufferedWriter output = new BufferedWriter(new FileWriter(decompressedPathName));
//
//        try {
//            BinaryTree<CodeTreeElement> current = codeTree;
//
//            while (bitInput.hasNext()) {
//                boolean bit = bitInput.readBit();
//
//                //false = 0 = left, true = 1 = right
//                if(bit == false) current = current.getLeft();
//                else current = current.getRight();
//
//                //if reached a leaf, output charachter and reset back to roon
//                if(current.isLeaf()){
//                    Character ch = current.getData().getChar();
//                    if (ch != null) output.write(ch);
//                    current = codeTree;
//                }
//            }
//        } finally{
//            bitInput.close();
//            output.close();
//        }
//
//    }
//
//    public static void main(String[] args) throws IOException {
//        String pathName = "inputs/singleLetter.txt";
//
//        HuffmanEncoder hi = new HuffmanEncoder();
//
//        boolean debug = false; // turn off for big files
//
//        //make comp and decomp names
//        int dot = pathName.lastIndexOf('.');
//        String compressedPathName = pathName.substring(0, dot) + "_compressed" + pathName.substring(dot);
//        String decompressedPathName = pathName.substring(0, dot) + "_decompressed" + pathName.substring(dot);
//
//
//
//        Map<Character, Long> freq = hi.countFrequencies(pathName);
//        if (debug) System.out.println("freq: " + freq);
//
//
//        BinaryTree<CodeTreeElement> tree = hi.makeCodeTree(freq);
//        if (debug) System.out.println("tree:\n" + tree);
//
//
//        Map<Character, String> codeMap = hi.computeCodes(tree);
//        if (debug) System.out.println("codes: " + codeMap);
//
//
//        hi.compressFile(codeMap, pathName, compressedPathName);
//        hi.decompressFile(compressedPathName, decompressedPathName, tree);
//
//        //size of compressed war and peace = 2214666
//
//
//
//
//    }
//}
