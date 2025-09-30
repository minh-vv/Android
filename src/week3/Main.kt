package week3

import kotlin.math.abs

class PhanSo(var tu: Int, var mau: Int){
    fun nhap(){
        while (true) {
            print("Tu: ")
            tu = readln().toInt()
            print("Mau: ")
            mau = readln().toInt()
            if (mau != 0) break;
            else print("Nhap lai")
        }
    }

    fun xuat(){
        print("$tu/$mau ")
    }

    private fun gcd(a: Int, b: Int): Int {
        return if (b == 0) a else gcd(b, a % b)
    }

    fun toiGian(){
        val ucln = gcd(abs(tu), abs(mau))
        tu /= ucln
        mau /= ucln
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    fun soSanh(ps : PhanSo): Int{
        val a = tu * ps.mau
        val b = ps.tu * mau
        return when{
            a < b -> -1
            a > b -> 1
            else -> 0
        }
    }

    fun cong(ps : PhanSo): PhanSo {
        val tuMoi = tu * ps.mau + ps.tu * mau
        val mauMoi = mau * ps.mau
        val kq = PhanSo(tuMoi, mauMoi)
        kq.toiGian()
        return kq
    }
}

fun main(){
    println("Nhap so luong phan so")
    val n = readln().toInt()
    val arr = Array(n){ PhanSo(1,1) }

    for (i in arr.indices){
        println("Nhap phan so thu ${i+1}")
        arr[i].nhap()
    }

    println("In mang")
    arr.forEach { it.xuat() }

    println("\nMang sau khi toi gian")
    arr.forEach {
        it.toiGian()
        it.xuat()
    }

    var tong = PhanSo(0,1)
    arr.forEach { tong = tong.cong(it) }

    print("\nTong = ")
    tong.xuat()

    val max = arr.maxByOrNull { it.tu.toDouble() / it.mau.toDouble() }
    print("\nPhan so lon nhat: ")
    max?.xuat()

    val sort = arr.sortedByDescending { it.tu.toDouble() / it.mau.toDouble() }
    println("\nMang sau khi sort giam dan:")
    sort.forEach { it.xuat() }
}
