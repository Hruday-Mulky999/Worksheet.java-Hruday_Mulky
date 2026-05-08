//Hruday Mulky
//Period 7
//1/26/26
//Worksheet.java
/* This program takes in the max no, min no, no questions, name of the file, and which operations to test andprints out a randomly generated worksheet which is a txt file
 * Working on:
 * Declaring file and writing to them using printwriter
 * Pseudocode:
 * import scanner, file, filenotfoundexception, ioexception,printwriter
 * class header
 *  D&I FVs-private int arrays firstNo and secondNo and double array answers
 *  constructor()
 *      Initialize the arrays to a length of 1
 *  main()
 *      Create instance of class called run
 *      use run to call create()
 *  create()
 *      Tell user what the program does
 *      D&I string orderOperation
 *      D&I int maxNo as -100 and int minNo as 100
 * 		while masNo is lesser than or equal to minNo
 *      	D&I string doneOperations and set it to the call of input()
 *      	set value of doneOperation to call getValues() sending in doneOperations maxNo and minNO
 * 			call saveWorksheet(), sending in doneOperations, maxNo, minNo and orderOperation
 *  input()
 * 		D&I string operation
 * 		D&I scanner read
 * 		D&I int noQuestion as -1
 * 		while noQuestions is lesser than or equal to 0
 * 			Ask user for the noQuestions
 * 			set noQuestions as read.nextInt()
 * 			if noQuestions is lesser than or equal to 0
 * 				tell user that the no of questions is not possible
 *      ask user if addition shold be there
 * 		if read.next() is equal to yes ignoring case
 * 			add a plus to operations
 *      ask user if subtraction shold be there
 *      if read.next() is equal to yes ignoring case
 *          add a minus to operations
 *      ask user if multiplication shold be there
 *      if read.next() is equal to yes ignoring case
 *          add an astrix to operations
 *      ask user if division shold be there
 *      if read.next() is equal to yes ignoring case
 *          add a / to operations
 *      Set length of arrays firstNo, secondNo, and answers to noQuestions
 * 		return operations
 * 	minNo() return an int
 * 		D&I scanner read
 * 		ask user of minimum no
 * 		return read.nextInt()
 * 	maxNo() return an int
 * 		D&I scanner read
 * 		ask user of maximum no
 * 		return read.nextInt()
 * 	getValues(String possibleOperations,int currentMaxNo, int currentMinNo)
 * 		D&I string symbols
 *      D&I int noNumbers as currentMaxNo-currentMinNo+1
 *      for loop where int i is 0, i<length of firstNo, and i increments each time
 *          save firstNo and secondNo at index i as a random no starting from currentMinNo and no of numbers as noNumbers
 *      for loop where int i is 0, i<length of firstNo, and i increments each time
 *          D&I int chooseOperation as a random number with no of numbers as length of operations
 *          D&I char chosen as the char at index chooseOperation
 *      	if chosen is a plus
 *          	save answers at index i as the sum of firstNo and secondNo at index i
 * 				add a plus to symbols
 *      	else if chosen is a minus
 *          	save answers at index i as the difference of firstNo and secondNo at index i
 *				add a minus to symbols
 *      	else if chosen is an astrix
 *          	save answers at index i as the product of firstNo and secondNo at index i
 * 				add an astrix to symbols
 *      	else if chosen is a slash
 * 				while secondNo at index i is 0
 * 					save secondNo at index i as a random no starting from currentMinNo and no of numbers as noNumbers
 *          	save answers at index i as the division of firstNo and secondNo at index i
 * 		return symbols
 * 	saveWorksheet(String finalOperations, int finalMaxNo, int finalMinNo,string finalOrderOperations) returns a string
 * 		D&I string header as null
 *      D&I scanner read
 *      ask user for name of file
 *      D&I string inFile as read.next()
 *      D&I File ioFile as a new File with name inFile
 *      D&I PrintWriter output as null
 * 		D&I boolean fielCheck as false
 * 		while !fileCheck
 * 			try
 * 				D&I scanner trying of the ioFIle
 *				tell user that the file already exists and whether they wish to append it
 * 				if read.next() is yes
 * 					set fileCheck as true
 * 			catch FIleNotFoundExceptions e
 * 				set fileCheck as true
 * 			if fileCheck is true
 * 				try
 * 					set utput as a new printwriter of the ioFile
 * 				catch the fileNotFoundxception
 * 					Tell user cannot find file
 * 					exit with code 1
 *      Print out the name and period using printf and output
 *      for loop where int i is 0, i<length of finalOperations, and i increments each time
 * 			if i is length of finalOperation -1 and length of finalOperations is not 1
 * 				add and to header
 *          else if i is not 0
 *              add a comma
 *          if char at i of finalOerations is a plus
 *              add Adiition to header
 *          else if char at i of finalOperations is a minus
 *              add subtraction to header
 *          else if char at i of finalOperations is an astrix
 *              add multiplication to header
 *          else if char at i of finalOperations is a slash
 *              add division to header
 * 		add final words inculding finalMinNo and finalMaxNo to header
 *      print out header and date using printf and output
 *      print 3 new lines
 *      D&I int noPrinted as 0
 *      D&I string currentQuestion as null
 *      create a for loop where int i starts a 0, runs when i is less then length of firstNo, and increments each time
 *          save currentQuestions as null
 *          add i+1 and a fullstop to currentQuestion
 *          add firstNo at index i to currentQuestion
 *          if char at index i of finalOrderOperations is a plus
 *              add a plus to currentQuestion
 *          else if char at index i of finalOrderOperations is a minus
 *              add a minus to currentQuestion
 *          else if char at index i of finalOrderOperations is an astrix
 *              add an X to currentQuestion
 *          else if char at index i of finalOrderOperations is a slash
 *              add a / to currentQuestion
 *          add secondNo and index i to currentQuestion
 *          add an equal to sign to currentQuestion
 *          print out currentQuestion using printf and output
 *          increment noPrinted
 *          if noPrited mod 4 is 0
 * 				print a blank line
 *      print the header for the answer key using output with 5 BLs before it
 *      set noPrinted to 0
 *      create a for loop where int i starts a 0, runs when i is less then length of firstNo, and increments each time
 *          save currentQuestions as null
 *          if answers[i]==division of firstNo[i] and secondNo[i]
 * 				add i+1 and a fullstop to currentQuestion
 * 				D&I string extraDecimalRemover and set it as answers at indx i
 * 				add a few zeros to extraDecimalRemover
 * 				set extraDecimalRemover as the substring of 0 and index of . +4
 * 				if the int value of the last char of extraDecimalRemover is between 5 and 9
 * 					D&I int newAscii as the int value of the second last char of extraDecimalRemover +1
 * 					set extraDecimalRemover as the subtring of 0 and length of extraDecimalRemover-2
 * 					add the char value of newAscii to extraDecimalRemover
 * 				else
 * 					set extraDecimalRemover as the subtring of 0 and length of extraDecimalRemover-1
 * 				create a for loop where int i is the length of extraDecimalRemove-1, runs when the char of extraDecimalRemover at index i is a :, decrements loop each time
 * 					if the char at loop-1 of extraDecimalRemover
 * 						D&I int newAscii as the int value of the char of extraDecimalRemover at index of loop-2 +1
 * 						set extraDecimalRemover as the subtring of 0 and loop-2
 * 						add the char value of newAscii and a fullstop to extraDecimalRemover
 * 						add two zeroes to extraDecimalRemover
 * 						decrement loop
 * 					else
 * 						D&I int newAscii as the int value of the char of extraDecimalRemover at index of loop-1 +1
 * 						set extraDecimalRemover as the subtring of 0 and loop-1
 * 						add the char value of newAscii to extraDecimalRemover
 * 						add 1 zero to extraDecimalRemover
 * 						if the fullstop does not exist
 * 							add a fullstop and two 00 to extraDecimalRemover
 * 				add extraDecimalRemover to currentQuestion
 * 			else
 * 				add i+1 and a fullstop to currentQuestion
 * 				add the long value of answers at index i to currentQuestion
 * 			use output and printf to print currentQUestion
 * 			increment noPrinted
 * 		close output
 */

import java.util.Scanner;//import scanner, file, filenotfoundexception, ioexception,printwriter
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
public class Worksheet//class header
{
    private int[] firstNo;//D&I FVs-private int arrays firstNo and secondNo
    private int[] secondNo;
    private double[] answers;//D&I FV private double aray answers
    public Worksheet()//constructor()
    {
        firstNo=new int[1];//save length of arrays as 1
        secondNo=new int[1];
        answers=new double[1];
    }
    public static void main(String[] args)//main method
    {
        Worksheet run = new Worksheet();//create instance of class called run
        run.create();//use run to call create()
    }
    public void create()//create()
    {
        System.out.println("Welcome to worksheet.java. This program takes in the max no,\n"+
        "min no, no questions, name of the file, and which operations to test and"+
        "\nprints out a randomly generated worksheet which is a txt file named what the user wishes\n");
        //tell user what the program does
        String orderOperation="";//D&I string orderOperation
        int maxNo=-100;//D&I int maxNo as -100
        int minNo=100;//D&I int maxNo as 100
        while(maxNo<=minNo)//while maxNo is lesser than or equal to minNo
        {
            minNo=minNo();//save minNo as call of minNo()
            maxNo=maxNo();//save maxNo as call of maxNo()
            if(maxNo<=minNo)//if maxNo is lesser than or equal to minNo
            {
                System.out.println("Maximum number cannot be larger than or equal to the minimum number. Try again\n");
                //tell user that it is not possible
            }
            else//else
            {
                String doneOperations=input();//D&I string doneOperations and save it to input()
                orderOperation=getValues(doneOperations,maxNo,minNo);//save orderOperation as call of getValues()
                //sending in doneOperations,maxNo,minNo
                saveWorksheet(doneOperations,maxNo,minNo,orderOperation);//call saveWorksheet()
                //sending in doneOperations, manNo, minNo, and orderOperation
            }
        }
    }
    public String input()//input()
    {
        String operations="";//D&I string operations as null
        Scanner read=new Scanner(System.in);//D&I scanner read
        int noQuestions=-1;//D&I int noQuestions as -1
        while(noQuestions<=0)//while noQuestions is less than or equal to 0
        {
            System.out.print("Please provide the number of questions you would like in the worksheet(must be an integer greater than 0): ");
            //ask user toenter the no of questions to try
            noQuestions=read.nextInt();//save noQuestions as read.nextInt()
            if(noQuestions<=0)//if no of questions is less than or euqla to 0
            {
                System.out.println("Cannot have a negative number of questions or no questions. Try again");
                //tell user that the no of questions is no possible
            }
        }
        System.out.print("Would you like to have addition(Answer \"yes\" to add it): ");//ask user for addition
        if(read.next().equalsIgnoreCase("Yes"))//if input is yes
        {
            operations+="+";//add a plus to operations
        }
        System.out.print("Would you like to have subtraction(Answer \"yes\" to add it): ");//ask user for subtraction
        if(read.next().equalsIgnoreCase("Yes"))//if input is yes
        {
            operations+="-";//add a minus to operations
        }
        System.out.print("Would you like to have multiplication(Answer \"yes\" to add it): ");//ask user for multiplication
        if(read.next().equalsIgnoreCase("Yes"))//if input is yes
        {
            operations+="*";//add a astrix to operations
        }
        System.out.print("Would you ike to have division(Answer \"yes\" to add it): ");//ask user for division
        if(read.next().equalsIgnoreCase("Yes"))//if input is yes
        {
            operations+="/";//add a slash to operations
        }
        firstNo=new int[noQuestions];//save firstNo with ength of noQuestions
        secondNo=new int[noQuestions];//save secondNo with ength of noQuestions
        answers=new double[noQuestions];//save answers with ength of noQuestions
        return operations;//return operations
    }
    public int minNo()//minNo() returns an int
    {
        Scanner read=new Scanner(System.in);//D&I scanner read
        System.out.print("Please enter the minimum number(must be an integer): ");//ask user for the minimum number
        return read.nextInt();//return read.nextInt()
    }
    public int maxNo()//maxNo() returns an int
    {
        Scanner read=new Scanner(System.in);//D&I scanner read
        System.out.print("Please enter the maximum number(must be larger than the minimum number and an integer): ");
        //ask user for maximum number
        return read.nextInt();//return read.nextInt()
    }
    public String getValues(String possibleOperations,int currentMaxNo,int currentMinNo)//getValues() takes in string possibleOperations
    // int currentMaxNo, int currentMinNo
    {
        String symbols="";//D&I string symbols
        int noNumbers=(currentMaxNo-currentMinNo)+1;//save no of numbers as currentMaxNo minus currentMinNo plus 1
        for(int i=0;i<firstNo.length;i++)//for loop where int i starts at 0, runs when i is lesser than length of firstNo, and i
        //increments each time
        {
            firstNo[i]=(int)(Math.random()*noNumbers+currentMinNo);//save firstNo at index i as a random no staring from currentMinNo and no of numbers as noNumbers
            secondNo[i]=(int)(Math.random()*noNumbers+currentMinNo);//save secondNo at index i as a random no staring from currentMinNo and no of numbers as noNumbers
        }
        for(int i=0;i<firstNo.length;i++)//for loop where int i starts at 0, runs when i is lesser than length of firstNo, and i
        //increments each time
        {
            int chooseOperation=(int)(Math.random()*(possibleOperations.length()));//D&I int choose operation as a int of a random no with no of numbers as length of possibleOperations
            char chosen=possibleOperations.charAt(chooseOperation);//D&I char chosen as the char at index chooseOperation of possibleOperations
            if(chosen=='+')//if chosen is a plus
            {
                answers[i]=firstNo[i]+secondNo[i];//save answer at index i as the sum
                symbols+="+";//add a plus symbol to symbols
            }
            else if(chosen=='-')//else if chosen is a minus
            {
                answers[i]=firstNo[i]-secondNo[i];//save answer at index i as the sum
                symbols+="-";//add a minus symbol to symbols
            }
            else if(chosen=='*')//else if chosen is an astrix
            {
                answers[i]=firstNo[i]*secondNo[i];//save answer at index i as the product
                symbols+="*";//add an astrix symbol to symbols
            }
            else if(chosen=='/')//else if chosen is a slash
            {
                while(secondNo[i]==0)//while second at index i is 0
                    secondNo[i]=(int)(Math.random()*noNumbers+currentMinNo);//save secondNo at index i as a random no staring from currentMinNo and no of numbers as noNumbers
                answers[i]=(double)(firstNo[i])/secondNo[i];//save answer at index i as the quotient
                symbols+="/";//add a slash symbol to symbols
            }
        }
        return symbols;//return symbols
    }
    public void saveWorksheet(String finalOperations,int finalMaxNo,int finalMinNo,String finalOrderOperations)
    //saveWorksheet takes in string finalOperations int finalMaxNo, int finalMinNo and string finalOrderOperations
    {
        String header="";//D&I string header
        Scanner read = new Scanner(System.in);//D&I scanner read
        System.out.print("Please enter the name of the worksheet(must have the .txt extension): ");//ask user for the name of the worksheet
        String inFile = read.next();//D&I string inFile as read.next()
        File ioFile = new File(inFile);//D&I  file ioFile as a new file with name of inFile
        PrintWriter output =null;//D&I printWriter output as null
        boolean fileCheck=false;//D&I boolean fileCheck as false
        while(!fileCheck)//while ! fileCheck is true
        {
            try//try
            {
                Scanner trying = new Scanner(ioFile);//D&I scanner trying of ioFile
                System.out.print("File already exists. Do you wish to append it?(Answer \"yes\" to append): ");//tell user that the file exits
                //and ask if they wish to append
                if(read.next().equalsIgnoreCase("yes"))//if the input yes
                    fileCheck=true;//save fileCheck as true
            }
            catch(FileNotFoundException e)//catch if the file is not found
            {
                fileCheck=true;//set fileCheck as true
            }
            if(fileCheck)//if fileCheck(is true)
            {
                try//try
                {
                    output = new PrintWriter(ioFile);//set output as a printwriter of the ioFile file
                }
                catch(FileNotFoundException e)//catch if the file does not exist
                {
                    System.out.println("Cannot find file");//tell user that the file cannot be found
                    System.exit(1);//exit with code 1
                }
            }
            if(!fileCheck)//if !fileCheck
            {
                System.out.print("Please enter the name of the worksheet(must have the .txt extension): ");//Ask user for name of worksheet
                inFile = read.next();//save inFile as read.next()
                ioFile = new File(inFile);//save ioFile as a new file with the name inFile
            }
        }
        output.printf("%80s\n","Name:_________________ Period:____");//print out the name and period of the worksheet using printf and output
        for(int i=0;i<finalOperations.length();i++)//for loop where int i starts at 0, runs when i is less than the length of finalOperations and i incremnets each time
        {
            if(i==finalOperations.length()-1&&finalOperations.length()!=1)//if i is 1 less than the length of finalOperations and length of finalOperations is not 1
                header+=" and";// add a space and and to header
            else if(i!=0)//else if i is not 0
                header+=",";//add a comma to header
            if(finalOperations.charAt(i)=='+')//if the char at index i of finalOperations is a plus
                header+=" Add";// add Add to header
            else if(finalOperations.charAt(i)=='-')//else if the char at index i of finalOperations is a minus
                header+=" Subtract";// add Subtract to header
            else if(finalOperations.charAt(i)=='*')//else if the char at index i of finalOperations is an astrix
                header+=" Multiply";// add Multiply to header
            else if(finalOperations.charAt(i)=='/')//else if the char at index i of finalOperations is a slash
                header+=" Divide";// add Divide to header
            if(i==0)//if i is 0
                header=header.trim();//save header with trimming it
        }
        header+=" practice: #s from "+finalMinNo+" to "+finalMaxNo;//add the finalMax and finalMin no to header
        output.printf("%-64s%16s",header,"Date:___________");//print header and date with printf and output
        output.println("\n\n\n");//print 3 BLs using output
        int noPrinted=0;//D&I int noPrinted
        String currentQuestion="";//D&I string currentQuestion
        for(int i=0;i<firstNo.length;i++)//for loop where int i starts at 0, runs when i is lesser than length of firstNo, and i
        //increments each time
        {
            currentQuestion="";//set currentQuestion as null
            currentQuestion+=(i+1)+". ";// add i+1 and a fullstop to currentQuestion
            currentQuestion+=firstNo[i];//add firstNo at index i to currentQuestion
            if(finalOrderOperations.charAt(i)=='+')//if the char at index i of finalOrderOperations is a plus
                currentQuestion+=" + ";//add a plus to currentQuestion
            else if(finalOrderOperations.charAt(i)=='-')//else if the char at index i of finalOrderOperations is a minus
                currentQuestion+=" - ";//add a minus to currentQuestion
            else if(finalOrderOperations.charAt(i)=='*')//else if the char at index i of finalOrderOperations is an astrix
                currentQuestion+=" X ";//add an X to currentQuestion
            else if(finalOrderOperations.charAt(i)=='/')//else if the char at index i of finalOrderOperations is a slash
                currentQuestion+=" / ";//add a slash to currentQuestion
            currentQuestion+=(secondNo[i]);// add secondNo at index i to currentQuestion
            currentQuestion+=(" = ");// add an equal to sign to currentQuestion
            output.printf("%-20s",currentQuestion);//use printf and output to print currentQuestion
            noPrinted++;//increment noPrinted
            if(noPrinted%4==0)//if noPrinted is a multiple of 4
                output.println("\n");//print a new line
        }
        output.println("\n\n\n\n\n\nAnswer key:");//print answer key header with 5 BLs before it
        noPrinted=0;//setNoPrinted as 0
        for(int i=0;i<firstNo.length;i++)//for loop where int i starts at 0, runs when i is lesser than length of firstNo, and i
        //increments each time
        {
            currentQuestion="";//set currentQuestion as null
            if(noPrinted%4==0)//if noPrinted is a multiple of 4
                output.println("\n");//print a new line using output
            if(answers[i]==(double)(firstNo[i])/secondNo[i])//if answers is the division of firstNo and secondNo all at index i
            {
                currentQuestion=(i+1)+". ";//add i+1 and a point to currentQuestion
                String extraDecimalRemover=""+answers[i];//D&I string extraDecimalRemover and set it as answers at index i
                extraDecimalRemover+="0000000";//add a few zeros to extraDecimalRemover
                extraDecimalRemover=extraDecimalRemover.substring(0,extraDecimalRemover.indexOf(".")+4);//set extraDecimalRemover as the substring of 0 and index of . +4
                if((int)(extraDecimalRemover.charAt(extraDecimalRemover.length()-1))>52&&(int)(extraDecimalRemover.charAt(extraDecimalRemover.length()-1))<58)
                //if the int value of the last char of extraDecimalRemover is between 5 and 9
                {
                    int newAscii=(int)(extraDecimalRemover.charAt(extraDecimalRemover.length()-2))+1;//D&I int newAscii as the int value of the second last char of extraDecimalRemover +1
                    extraDecimalRemover=extraDecimalRemover.substring(0,extraDecimalRemover.length()-2);//set extraDecimalRemover as the subtring of 0 and length of extraDecimalRemover-2
                    extraDecimalRemover+=(char)(newAscii);//add the char value of newAscii to extraDecimalRemover
                }
                else//else
                {
                    extraDecimalRemover=extraDecimalRemover.substring(0,extraDecimalRemover.length()-1);//set extraDecimalRemover as the subtring of 0 and length of extraDecimalRemover-1
                }
                for(int loop = extraDecimalRemover.length()-1;extraDecimalRemover.charAt(loop)==':';loop--)
                //create a for loop where int i is the length of extraDecimalRemove-1, runs when the char of extraDecimalRemover at index i is a :, decrements loop each time
                {
                    if(extraDecimalRemover.charAt(loop-1)=='.')//if the char at loop-1 of extraDecimalRemover
                    {
                        int newAscii=(int)(extraDecimalRemover.charAt(loop-2))+1;//D&I int newAscii as the int value of the char of extraDecimalRemover at index of loop-2 +1
                        extraDecimalRemover=extraDecimalRemover.substring(0,loop-2);//set extraDecimalRemover as the subtring of 0 and loop-2
                        extraDecimalRemover+=(char)(newAscii)+".";//add the char value of newAscii and a fullstop to extraDecimalRemover
                        extraDecimalRemover+="00";//add two zeroes to extraDecimalRemover
                        loop--;//decrement loop
                    }
                    else//else
                    {
                        int newAscii=(int)(extraDecimalRemover.charAt(loop-1))+1;//D&I int newAscii as the int value of the char of extraDecimalRemover at index of loop-1 +1
                        extraDecimalRemover=extraDecimalRemover.substring(0,loop-1);//set extraDecimalRemover as the subtring of 0 and loop-1
                        extraDecimalRemover+=(char)(newAscii);//add the char value of newAscii to extraDecimalRemover
                        extraDecimalRemover+="0";//add 1 zero to extraDecimalRemover
                            if(extraDecimalRemover.indexOf(".")==-1)//if the fullstop does not exist
                            extraDecimalRemover+=".00";//add a fullstop and two 00 to extraDecimalRemover
                    }
                }
                currentQuestion+=extraDecimalRemover;//add extraDecimalRemover to currentQuestion
            }
            else//else
            {
                currentQuestion+=(i+1)+". ";//Add i+1 and a fullstop to currentQuestion
                currentQuestion+=(long)(answers[i]);// add the logn value of answers at index i to currentQuestion
            }
            output.printf("%-20s",currentQuestion);//use printf and output to print currentQuestion
            noPrinted++;//increment noPrinted
        }
        output.close();//close output
    }
}
