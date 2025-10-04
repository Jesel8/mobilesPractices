class Roots(private var a: Float, private var b: Float, private var c: Float) {

    fun getDiscriminant(): Float {
        return (b * b) - 4 * a * c
    }

    fun hasRoots(): Boolean {
        return getDiscriminant() >= 0
    }

    fun hasRoot(): Boolean {
        return getDiscriminant() == 0f
    }

    fun getRoots() {
        if (hasRoots()) {
            val discriminant = getDiscriminant()
            if (discriminant > 0) {
                val root1 = (-b + Math.sqrt(discriminant.toDouble())) / (2 * a)
                val root2 = (-b - Math.sqrt(discriminant.toDouble())) / (2 * a)
                println("The two solutions are: x1 = $root1, x2 = $root2")
            } else {
                println("The equation has a single real root.")
                getRoot()
            }
        } else {
            println("The equation has no real solutions.")
        }
    }

    fun getRoot() {
        if (hasRoot()) {
            val root = -b / (2 * a)
            println("The single solution is: x = $root")
        } else {
            println("There is no single real root.")
        }
    }

    fun calculate() {
        println("Discriminant: ${getDiscriminant()}")
        if (hasRoots()) {
            getRoots()
        } else {
            println("The equation has no real solutions.")
        }
    }
}
