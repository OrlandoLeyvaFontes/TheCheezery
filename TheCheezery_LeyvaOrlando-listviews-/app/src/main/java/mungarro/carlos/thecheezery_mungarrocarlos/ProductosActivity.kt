package leyva.orlando.thecheezery_leyvaOrlando

import android.R.attr.category
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_productos)

        agregarProductos()
        val category = intent.getStringExtra("category")

        val imgCategory: ImageView = findViewById(R.id.imgCategory)
        val listView: ListView = findViewById(R.id.listview)

        when (category) {
            "coldDrinks" -> {
                imgCategory.setImageResource(R.drawable.colddrinks)
                listView.adapter = AdaptadorProductos(this, coldDrinks)
            }
            "hotDrinks" -> {
                imgCategory.setImageResource(R.drawable.hotdrinks)
                listView.adapter = AdaptadorProductos(this, hotDrinks)
            }
            "sweets" -> {
                imgCategory.setImageResource(R.drawable.sweets)
                listView.adapter = AdaptadorProductos(this, sweets)
            }
            "salties" -> {
                imgCategory.setImageResource(R.drawable.salties)
                listView.adapter = AdaptadorProductos(this, salties)
            }
            "combos" -> {

                // Puedes agregar la lista de combos más adelante
                listView.adapter = AdaptadorProductos(this, ArrayList())
            }
            "custom" -> {
                // Puedes agregar la lista de customizables más adelante
                listView.adapter = AdaptadorProductos(this, ArrayList())
            }
            else -> {
                imgCategory.setImageResource(R.drawable.colddrinks)
                listView.adapter = AdaptadorProductos(this, coldDrinks)
            }
        }


    }

     var coldDrinks = ArrayList<Product>()
     var hotDrinks = ArrayList<Product>()
     var sweets = ArrayList<Product>()
     var salties = ArrayList<Product>()


        fun agregarProductos(){

            // Cold drinks
            coldDrinks.add(Product("Caramel Frap", R.drawable.caramelfrap, "Caramel syrup meets coffee, milk and ice and whipped cream and buttery caramel sauce layer the love on top.", 5.0))
            coldDrinks.add(Product("Chocolate Frap", R.drawable.chocolatefrap, "Rich mocha-flavored sauce meets up with chocolaty chips, milk and ice for a blender bash.", 6.0))
            coldDrinks.add(Product("Cold Brew", R.drawable.coldbrew, "Created by steeping medium-to-coarse ground coffee in room temperature water for 12 hours or longer.", 3.0))
            coldDrinks.add(Product("Matcha Latte", R.drawable.matcha, "Leafy taste of matcha green tea powder with creamy milk and a little sugar for a flavor balance that will leave you feeling ready and raring to go.", 4.0))
            coldDrinks.add(Product("Oreo Milkshake", R.drawable.oreomilkshake, "Chocolate ice cream and Oreo cookies. Topped with whipped cream, cocoa, and chocolate syrup.", 7.0))
            coldDrinks.add(Product("Peanut Milkshake", R.drawable.peanutmilkshake, "Vanilla ice cream mixed with peanut butter and chocolate.", 7.0))

            // hot drinks-
            hotDrinks.add(Product("Latte", R.drawable.latte, "Coffee drink made with espresso and steamed milk.", 6.0))
            hotDrinks.add(Product("Hot Chocolate", R.drawable.hotchocolate, "Heated drink consisting of shaved chocolate, topped with marshmallows.", 5.0))
            hotDrinks.add(Product("Espresso", R.drawable.espresso, "Full-flavored, concentrated form of coffee.", 4.0))
            hotDrinks.add(Product("Chai Latte", R.drawable.chailatte, "Spiced tea concentrate with milk.", 6.0))
            hotDrinks.add(Product("Capuccino", R.drawable.capuccino, "Espresso-based coffee drink, prepared with steamed foam.", 7.0))
            hotDrinks.add(Product("American Coffee", R.drawable.americano, "Espresso with hot water.", 2.0))

            //  Dulces
            sweets.add(Product("Blueberry Cake", R.drawable.blueberrycake, "Vanilla cake flavor, topped with cheese topping and blueberries.", 6.0))
            sweets.add(Product("Chocolate Cupcake", R.drawable.chocolatecupcake, "Chocolate cupcakes topped with butter cream and cherries.", 3.0))
            sweets.add(Product("Lemon Tartalette", R.drawable.lemontartalette, "Pastry shell with a lemon flavored filling.", 4.0))
            sweets.add(Product("Red Velvet Cake", R.drawable.redvelvetcake, "Soft, moist, buttery cake topped with an easy cream cheese frosting.", 6.0))
            sweets.add(Product("Cherry Cheesecake", R.drawable.strawberrycheesecake, "This cherry-topped cheesecake is creamy and delicious.", 7.0))
            sweets.add(Product("Tiramisu", R.drawable.tiramisu, "Coffee-flavored Italian dessert.", 6.0))

            // Salados-
            salties.add(Product("Chicken Crepes", R.drawable.chickencrepes, "Fine crepes stuffed with Alfredo chicken, spinach and mushrooms.", 6.0))
            salties.add(Product("Club Sandwich", R.drawable.clubsandwich, "A delicious sandwich served with french fries.", 5.0))
            salties.add(Product("Panini", R.drawable.hampanini, "Sandwich made with Italian bread served warm by grilling.", 4.0))
            salties.add(Product("Philly Cheese Steak", R.drawable.phillycheesesteak, "Smothered in grilled onions, green peppers, mushrooms, and Provolone.", 6.0))
            salties.add(Product("Nachos", R.drawable.nachos, "Tortilla chips layered with beef and melted cheddar cheese. Served with fried beans, guacamole, pico de gallo, and sour cream.", 7.0))
        }

private class AdaptadorProductos: BaseAdapter{

    var productos = ArrayList<Product>()
    var contexto: Context? = null

    constructor(contexto: Context, productos: ArrayList<Product>){

        this.productos = productos
        this.contexto = contexto

    }

    override fun getCount(): Int {
        return productos.size
    }

    override fun getItem(p0: Int): Any? {
            return productos[p0]
    }

    override fun getItemId(p0: Int): Long {
        return p0.toLong()
    }

    override fun getView( p0: Int, p1: View?, p2: ViewGroup?): View? {

        var prod = productos[p0]
        var inflador = LayoutInflater.from(contexto)
        var vista = inflador.inflate(R.layout.producto_view,null)

        var imagen = vista.findViewById(R.id.producto_img)    as ImageView
        var nombre = vista.findViewById(R.id.producto_nombre) as TextView
        var desc   = vista.findViewById(R.id .producto_desc)  as TextView
        var precio = vista.findViewById(R.id.producto_precio) as TextView

        imagen.setImageResource(prod.image)
        nombre.setText(prod.name)
        desc.setText(prod.description)
        precio.setText("$${prod.price}")

        return vista


    }

}


}