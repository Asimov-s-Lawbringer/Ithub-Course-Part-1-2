package Algs.Hash;

public class HashFunction {
        // На вход h3fu4d1...
    public static String toHash32(String str){
        final int RANDOM_SEED = 0b01001011110101100101010001111000;

        StringBuilder volatileString = new StringBuilder();
        for (char c : str.toCharArray()){ // перебираем строку посимвольно
            int currentASCISymbol = (int) c; // преобразуем каждый символ в asci
            String currASCIsymToString = currentASCISymbol + ""; //ASCI символы в строку
            volatileString.append(currASCIsymToString); // и конкатенируем
        }

        int volatileStringToInt = Integer.parseInt(volatileString.toString()); //парсим строку в инты (все ещё ASCI
        String binaryString = Integer.toBinaryString(volatileStringToInt); //ASCI в бинарное представление и в стринг

        int lengthOfString = binaryString.length(); //длина строки бинарной
        int amountOfIterations = lengthOfString / 8;
        //int binaryIntStringThatReadyForAction = Integer.parseInt(binaryString);

        int i = 0;
        int j = 0;
        String StringSeed = RANDOM_SEED + "";
        StringBuilder FinalStringResultInBinary = new StringBuilder();
        while (i != amountOfIterations){
            String currBinaryStringCut = binaryString.substring(j, j+8); //вырезка из бинарной строки
            int currBinaryIntCut = Integer.parseInt(currBinaryStringCut); //бинарная строка из стринг в инт чтобы умножать
            String currCutSeed = StringSeed.substring(j, j+8);
            int currBinarySeedCutInInt = Integer.parseInt(currCutSeed); //готовая вырезка из сида чтобы умножать

            int cut_result = currBinaryIntCut & currBinarySeedCutInInt;
            String cut_result_string = cut_result + "";
            FinalStringResultInBinary.append(cut_result_string);

            //String currBinaryStringCutAfterInt = Integer.toBinaryString(currBinaryIntCut);

            j+=8;
            i++;
        }
        String Result = FinalStringResultInBinary.toString();
        int FinalResult = Integer.parseInt(Result);
        String hexResultRETURN_ME = Integer.toHexString(FinalResult);

        return hexResultRETURN_ME; //TODO сделать обрезку по размеру
    }

}
