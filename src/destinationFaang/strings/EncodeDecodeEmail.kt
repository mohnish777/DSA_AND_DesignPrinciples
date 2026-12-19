package destinationFaang.strings

class EncodeDecodeEmail {

    fun encode(email: String): String {
        val splitUserNameAndDomain = email.split("@")
        val userName = splitUserNameAndDomain[0]
        val brandPlusDomain = splitUserNameAndDomain[1].split(".")
        val brand = brandPlusDomain[0]

        val sb = StringBuilder()

        if (userName.length < 2) {
            sb.append(email.take(2))
            sb.append("@")
            sb.append("*".repeat(brand.length))
            sb.append(".com")
        } else if (userName.length > 2) {
            val star = userName.replaceRange(startIndex = 2, endIndex = userName.length, "*".repeat(userName.length - 2))
            sb.append(star)
            sb.append("@")
            sb.append("*".repeat(brand.length))
            sb.append(".com")
        }
        return sb.toString()
    }
}

fun main() {
    val obj = EncodeDecodeEmail()
//    println("mohnish".take(2))
//    println("mohnish".replaceRange(startIndex = 3, endIndex = 5, "Kris"))
    println(obj.encode("mohnish@condenast.com"))
}