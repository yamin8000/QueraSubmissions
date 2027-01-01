#include<iostream>

bool is_perfect(int input) {
	if (input < 6) return false;
	else if (input == 6) return true;
	else {
		int temp = (input / 2) + 1;
		int sum = 1;
		for (int _index = 2; _index < temp; _index++) {
			if (input % _index == 0)
				sum += _index;
		}
		if (sum == input) return true;
		else return false;
	}
}

int main() {
	int n;
	std::cin >> n;
	if (is_perfect(n)) std::cout << "YES";
	else std::cout << "NO";
}
