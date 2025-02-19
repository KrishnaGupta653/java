#include <iostream>
#include <vector>
#include <unordered_set>
#include <string>
using namespace std;
class PlayfairCipher {
private:
    char matrix[5][5];
    unordered_set<char> usedChars;
    void createMatrix(const string& key) {
        string formattedKey = "";
        for (char ch : key) {
            if (ch == 'J') ch = 'I';
            if (usedChars.find(ch) == usedChars.end() && ch != ' ') {
                formattedKey += ch;
                usedChars.insert(ch);
            }
        }
        for (char ch = 'A'; ch <= 'Z'; ++ch) {
            if (ch == 'J') continue;
            if (usedChars.find(ch) == usedChars.end()) {
                formattedKey += ch;
                usedChars.insert(ch);
            }
        }
        int index = 0;
        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 5; ++j) {
                matrix[i][j] = formattedKey[index++];
            }
        }
    }
    pair<int, int> findPosition(char ch) {
        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 5; ++j) {
                if (matrix[i][j] == ch) {
                    return {i, j};
                }
            }
        }
        return {-1, -1};
    }
    string prepareText(const string& text) {
        string preparedText = "";
        for (char ch : text) {
            if (ch == ' ') continue;
            if (ch == 'J') ch = 'I';
            preparedText += ch;
        }
        string result = "";
        for (size_t i = 0; i < preparedText.length(); i += 2) {
            result += preparedText[i];
            if (i + 1 < preparedText.length()) {
                if (preparedText[i] == preparedText[i + 1]) {
                    result += 'X';
                    --i;
                } else {
                    result += preparedText[i + 1];
                }
            } else {
                result += 'X';
            }
        }
        return result;
    }

public:
    PlayfairCipher(const string& key) {
        createMatrix(key);
    }

    string encrypt(const string& plaintext) {
        string preparedText = prepareText(plaintext);
        string ciphertext = "";

        for (size_t i = 0; i < preparedText.length(); i += 2) {
            char a = preparedText[i];
            char b = preparedText[i + 1];
            auto posA = findPosition(a);
            auto posB = findPosition(b);

            if (posA.first == posB.first) {  // Same row
                ciphertext += matrix[posA.first][(posA.second + 1) % 5];
                ciphertext += matrix[posB.first][(posB.second + 1) % 5];
            } else if (posA.second == posB.second) {  // Same column
                ciphertext += matrix[(posA.first + 1) % 5][posA.second];
                ciphertext += matrix[(posB.first + 1) % 5][posB.second];
            } else {  // Rectangle
                ciphertext += matrix[posA.first][posB.second];
                ciphertext += matrix[posB.first][posA.second];
            }
        }

        return ciphertext;
    }
};

int main() {
    string key, plaintext;
    cout << "Enter the key: ";
    getline(cin, key);
    cout << "Enter the plaintext: ";
    getline(cin, plaintext);

    PlayfairCipher cipher(key);
    string ciphertext = cipher.encrypt(plaintext);

    cout << "Ciphertext: " << ciphertext << endl;
    return 0;
}
