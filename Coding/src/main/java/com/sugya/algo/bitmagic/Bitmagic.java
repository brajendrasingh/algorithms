package com.sugya.algo.bitmagic;

import java.util.Random;

public class Bitmagic {

	public int isPowerOfTwo(int n) {

		int count = 0;

		if (n > 0 && (n & (n - 1)) == 0)
			return n;

		while (n > 0) {
			n >>= 1;
			count++;
		}
		return 1 << count;
	}

	public int isDivisibleBy3(int n) {

		int odd = 0;
		int even = 0;

		while (n != 0) {

			if ((n & 1) == 1)
				even++;

			n >>= 1;

			if ((n & 1) == 1)
				odd++;

			n >>= 1;
		}

		return Math.abs(even - odd);
	}

	public boolean getParity(int n) {
		boolean parity = false;

		while (n > 0) {
			parity = !parity;
			n = n & (n - 1);
		}
		return parity;
	}

	public double getFirstSetBit(int n) {

		return Math.log1p(n);
	}

	public double getLog2(int n) {

		return (Math.log(n)/Math.log(2));
	}

	public static void testBits() {
		System.out.println("********************************Bits************************************");
		com.sugya.algo.bitmagic.Bitmagic bit = new com.sugya.algo.bitmagic.Bitmagic();
		Random r = new Random();
		int a = r.nextInt(30);
		int b = r.nextInt(10);

		System.out.println("Next 2's Power of " + a + " is :  " + bit.isPowerOfTwo(a));

		if (bit.isDivisibleBy3(a) % 3 == 0)
			System.out.println(a + " is Divisible by 3 ");
		else
			System.out.println(a + " is not Divisible by 3 ");

		if (bit.getParity(a))
			System.out.println(a + " has odd parity");
		else
			System.out.println(a + " has even parity");

		System.out.println("Log(" + a + ") is  " + bit.getFirstSetBit(a));
		System.out.println("Log2(" + a + ") is  " + bit.getLog2(a));
	}
}
