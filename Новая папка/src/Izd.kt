open class Izd (val name: String, val price: Double, val isGluteinFree:Boolean){
    fun GetInfo(){
        println("Название: $name")
        println("Цена: $price")
        println("Без глютена: ${if (isGluteinFree)"Да" else "Нет"}")
    }
    fun Dengi(budget:Double):Boolean{
        return price<=budget
    }
    fun Skidka(persSkidka:Double):Double{
        val persSkidka=price*(persSkidka/100)
        return String.format("%.2",persSkidka).toDouble()
    }
}