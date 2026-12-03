package com.example.a126lttd02_act88_2415053122305.helper

fun String.chuanHoaten_2305():String = this.trim()

fun String.vietTatten_2305():String =
    this.trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .joinToString (""){it.first().uppercaseChar().toString()}

object QuyTacVatTu_2305{
    fun taoMaVatTu_2305(soThuTu: Int): String = "VT$soThuTu"

    fun phanLoi_2305(soLuong:Int):String = when (soLuong){
        in 1..3 -> "Ton it"
        in 4..6 -> "Ton vua"
        in 7..9 -> "Ton nhieu"
        else -> "Khong hop le"
    }
}