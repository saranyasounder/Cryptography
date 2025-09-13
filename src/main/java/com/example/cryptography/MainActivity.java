package com.example.cryptography;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

/*
code for cryptography by Saranya Sounder Rajan. (3/21/23)
This code performs both decryption and encryption for caesar, scytale and vignere ciphers.
*/
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    RadioButton Scytale;
    RadioButton Caesar;
    RadioButton Vignere;
    EditText Text;
    EditText Message;
    EditText Key;
    Button Decrypt;
    Button Encrypt;
    String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    int updated_index;
    int encrypt_index;
    int mIndex;
    int keyIndex;
    String mode;
    String cipherTxt;
    String encryptTxt;
    String decryptTxt;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Decrypt = (Button) this.findViewById(R.id.button1);
        Decrypt.setOnClickListener(this);
        Encrypt = (Button) this.findViewById(R.id.button2);
        Encrypt.setOnClickListener(this);
        Scytale = (RadioButton) this.findViewById(R.id.radio1);
        Scytale.setOnClickListener(this);
        Caesar = (RadioButton) this.findViewById(R.id.radio2);
        Caesar.setOnClickListener(this);
        Vignere = (RadioButton) this.findViewById(R.id.radio3);
        Vignere.setOnClickListener(this);
        Text = (EditText) this.findViewById(R.id.text1);
        Message = (EditText) this.findViewById(R.id.text2);
        Key = (EditText) this.findViewById(R.id.text3);

    }

    @Override
    public void onClick(View v) {
        if (v.equals(Caesar)) {//declaring which cipher to do.
            mode = "caesar";
        }
        if (v.equals(Vignere)) {
            mode = "vignere";
        }
        if (v.equals(Scytale)) {
            mode = "scytale";
        }


          if (mode == "caesar") {
              if (v.equals(Encrypt)) {// encrypt for caesar
                  caesarEncrypt();
              }
              if (v.equals(Decrypt)){//decrypt for caesar
                  caesarDecrypt();
              }
          }
        if (mode == "vignere") {
            if (v.equals(Encrypt)) {//encrypt for vignere
                vignereEncrypt();
            }
            if (v.equals(Decrypt)) {//decrypt for vignere
                vignereDecrypt();
            }
        }
            if (mode == "scytale") {
                if (v.equals(Encrypt)) {//encrypt for scytale
                    scytaleEncrypt();
                }
                if (v.equals(Decrypt)){//decrypt for scytale
                    scytaleDecrypt();
                }

        }

    }
    public void caesarEncrypt(){//encryption code for caesar
        String input = Text.getText().toString();
        input = input.toUpperCase();
        int number = Integer.parseInt(Key.getText().toString());
        encryptTxt="";
            for (int i = 0; i <input.length(); i++) {
                // checking the condition for text to be
                if (input.charAt(i) != ' ') {//disregard spaces
                    mIndex = alphabet.indexOf(input.charAt(i));
                    // index is being updated so that next and final index be used for ciphertext
                    updated_index = number + alphabet.indexOf(input.charAt(i));
                    if (updated_index >= alphabet.length()) {
                        encrypt_index = updated_index - alphabet.length();
                    } else
                        encrypt_index = updated_index;
                    // substring is used so that every character
                    encryptTxt = encryptTxt + alphabet.substring(encrypt_index, encrypt_index + 1);
                    Message.setText(encryptTxt);
            }
        }
    }
    public void caesarDecrypt(){//Decryption code for Caesar
        String input = Text.getText().toString();
        input = input.toUpperCase();
        int number = Integer.parseInt(Key.getText().toString());
        decryptTxt = "";
        for (int i = 0; i < input.length(); i++) {
            // get index of each character of input in ALPHABET
            mIndex = alphabet.indexOf(input.charAt(i));

            // get decrypted char for each char of input
            updated_index = (mIndex - number) % 26;

            // if updated_index is negative
            if (updated_index < 0){
                updated_index = alphabet.length() + updated_index;
            }
            char decryptChar = alphabet.charAt(updated_index);

            // add decryptChar to decryptTxt
            decryptTxt += decryptChar;
            Message.setText(decryptTxt);
        }
    }
    public void vignereEncrypt(){//vignere encryption
        String input = Text.getText().toString();
        input = input.toUpperCase();
        String shiftKey = Key.getText().toString();
        shiftKey = shiftKey.toUpperCase();
        encryptTxt ="";// empty string
        for (int i = 0, j = 0; i < input.length(); i++) {
            if (input.charAt(i)!= ' ') {
                char letter = input.charAt(i);
                encryptTxt += (char) (((letter - 65) + (shiftKey.charAt(j) - 65)) % 26 + 65);//updating each character according to acii
                j = ++j % shiftKey.length();
                Message.setText(encryptTxt);
            }
        }

    }

    public void vignereDecrypt(){// decryption code for vigenere
        String input = Text.getText().toString();
        input = input.toUpperCase();
        String shiftKey = Key.getText().toString();
        shiftKey = shiftKey.toUpperCase();
        decryptTxt ="";//empty string
        for (int i = 0, j = 0; i < input.length(); i++) {
            if (input.charAt(i)!= ' ') {
                char letter = input.charAt(i);
                decryptTxt += (char) ((letter - shiftKey.charAt(j)+26) % 26 + 65);//doing the opposite to decrypt
                j = ++j % shiftKey.length();
                Message.setText(decryptTxt);
            }
        }
    }
    public void scytaleEncrypt(){// encryption code for scytale
        String input = Text.getText().toString();
        input = input.toUpperCase();
        input = input.replace(" ", "");//get rid of spaces
        int height = Integer.parseInt(Key.getText().toString());//getting height from the input
        int width = 0;// initializing width
        int rowsWithoutExtra = 0;
        if (height != 0){
            if(input.length()%height>0){
                width = (input.length()/height) + 1;// adding one more row
                rowsWithoutExtra = (input.length()%height)-1;
            }else{
                width = input.length()/height;
                rowsWithoutExtra= -1;
            }
        }
        encryptTxt="";
        char[][] table = new char[height][width];
        int count =0;
        for (int j = 0; j < width; j++) {
            for (int i = 0; i < height; i++) {
                if (rowsWithoutExtra == -1) {// when all the boxes are filled in the table
                        table[i][j] = input.charAt(count);//adding characters to the table
                        count++;
                    } else {
                    if (i<= rowsWithoutExtra) {
                        table[i][j] = input.charAt(count);
                        count++;
                    } else {
                            if (j == (width -1 )) {//filling empty spaces
                                table[i][j] = '@';
                            } else {
                                table[i][j] = input.charAt(count);
                                count++;
                            }
            }
                }
            }
        }
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
               encryptTxt +=Character.toString(table[i][j]);// adding the characters across the order.
            }
        }
        encryptTxt = encryptTxt.replace("@","");
        Message.setText(encryptTxt);
    }
    public void scytaleDecrypt(){// decryption code for scytale
        String input = Text.getText().toString();
        input = input.toUpperCase();
        input = input.replace(" ", "");
        int height = Integer.parseInt(Key.getText().toString());
        int width = 0;
        int rowsWithoutExtra = 0;
        if (height != 0){//similar to encryption
            if(input.length()%height>0){
                width = (input.length()/height) + 1;
                rowsWithoutExtra = (input.length()%height) - 1;
            }else{
                width = input.length()/height;
                rowsWithoutExtra= -1;
            }
        }
        decryptTxt="";
        char[][] table = new char[height][width];
        int count =0;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (rowsWithoutExtra == -1) {
                    table[i][j] = input.charAt(count);
                    count++;
                }
                else {
                    if (i <= rowsWithoutExtra) {
                        table[i][j] = input.charAt(count);
                        count++;
                    } else {
                        if (j == (width - 1) ) {
                            table[i][j] = '@';
                        } else {
                            table[i][j] = input.charAt(count);
                            count++;
                        }
                    }
                }
            }
        }
        for (int j = 0; j < height; j++) {// going the opposite way to decrypt
            for (int i = 0; i < width; i++) {
                decryptTxt +=Character.toString(table[i][j]);
            }
        }
        decryptTxt = decryptTxt.replace('@', ' ');
        Message.setText(decryptTxt);
    }
}



