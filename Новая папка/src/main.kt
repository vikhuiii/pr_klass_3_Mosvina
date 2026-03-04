fun main(){
    var obj=Array<Izd?>(3){null}
    for(i in 0 until 3){
        println("Введите название:")
        var name=readlnOrNull()?:"Без названия"
        println("Введите цену:")
        var price:Double
        while(true){
            val answer= readlnOrNull()
            price=answer?.toDoubleOrNull()?:-1.0
            if(price>0)break
            else println("Ошибка введите корректную цену")
        }
        var isGluteinFree:Boolean
        while(true){
            println("Без глютена?")
            val answer= readln()
            isGluteinFree=when(answer){
                "да"->true
                "нет"->false
                else->{
                    println("Ошибка, введите корректный ответ")
                    continue
                }
            }
            break
        }
        obj[i]=Izd(name,price,isGluteinFree)
    }
    println("------------")
    println("Все продукты:")
    obj[0]?.GetInfo()
    obj[1]?.GetInfo()
    obj[2]?.GetInfo()
    println("-----------")
    println("Проверки")
    println("Введите ваш бюджет:")
    val bud=readlnOrNull()?.toDoubleOrNull()?:0.0
    if(bud>0){
        println("Продукты доступные в рамках бюджета")
        for(obj in obj)
        {
            if(obj?.Dengi(bud)==true){
                println("${obj?.name}-Можно купить")
            }
        }
    }
    else println("Нет продуктов под ваш бюджет")
    println("Проверка скидки")
    println("Введите размер скидки")
    val skid= readlnOrNull()?.toDoubleOrNull()?:0.0
    if(skid in 1.0..100.0){
        for(obj in obj){
            val newPrice=obj?.Skidka(skid)
            println("${obj?.name}: $newPrice")
        }
    }
    else println("Неправильное число")
    println("Проверка глютена")
    println("Безглютеновые продукты:")
    for (obj in obj){
        if(obj?.isGluteinFree==true){
            println("${obj?.name}")
        }
    }
}