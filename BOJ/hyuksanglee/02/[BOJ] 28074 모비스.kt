fun main(args:Array<String>)=with(System.`in`.bufferedReader()){
   val map = mutableMapOf<String,Int>()
    map["M"]=1
    map["O"]=1
    map["B"]=1
    map["I"]=1
    map["S"]=1

    var result = "YES"
    val input = readLine().split("")
    for(s in input){
        if(map.containsKey(s)){
            if(map[s]!!>0){
                map[s]=map[s]!!-1
            }
        }
    }

    for(m in map){
        if(m.value != 0){
            result="NO"
            break
        }
    }

    println(result)
}
