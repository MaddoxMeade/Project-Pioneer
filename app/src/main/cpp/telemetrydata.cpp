#include "telemetrydata.h"

using namespace std;

int telemetryArray[ArrayLENGTH] = {};
int* pointer = &telemetryArray[0];

int createRandom(){
    static random_device random;
    static mt19937 gen(random());
    uniform_int_distribution<int> dist(1, 100);
    return dist(gen);
}

void arrayInitialiser(){
    int i;
    for (i = 0;i<ArrayLENGTH;i++){
        *(pointer+i) = createRandom();
    }
}
void fileOutput(){
    ofstream output("main/assets/Telemetry.txt",std::ios::trunc);
    for (int i : telemetryArray)
        output << i << endl;

}
