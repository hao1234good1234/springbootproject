package com.happy.newjava;

public class SealedTest {
    public static void main(String[] args) {


    }
}
sealed class animal permits dog, cat{
    // 只允许子类dog和cat继承，不允许其他类继承
}
non-sealed class dog extends animal{
    // 只允许子类dog和cat继承
}
non-sealed class cat extends animal{
    // 只允许子类dog和cat继承
}

class taidi extends dog{
    // taidi类可以继承dog类
}