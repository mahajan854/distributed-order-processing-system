import { useEffect, useState } from "react";

import api from "../api/api";


function Products() {


    const [products, setProducts] = useState([]);


    const [product, setProduct] = useState({

        name:"",
        price:"",
        stock:""

    });



    const loadProducts = () => {


        api.get("/products")
            .then(response => {

                setProducts(response.data);

            });

    };



    useEffect(() => {

        loadProducts();

    }, []);




    const addProduct = () => {


        api.post("/products", product)
            .then(() => {


                alert("Product Added Successfully");


                setProduct({

                    name:"",
                    price:"",
                    stock:""

                });


                loadProducts();


            });


    };





    return (

        <div className="container mt-5">


            <div className="card shadow p-4">


                <h3>Add Product</h3>


                <input

                    className="form-control mt-3"

                    placeholder="Product Name"

                    value={product.name}

                    onChange={(e)=>

                        setProduct({

                            ...product,

                            name:e.target.value

                        })

                    }

                />




                <input

                    className="form-control mt-3"

                    placeholder="Price"

                    value={product.price}

                    onChange={(e)=>

                        setProduct({

                            ...product,

                            price:e.target.value

                        })

                    }

                />



                <input

                    className="form-control mt-3"

                    placeholder="Stock"

                    value={product.stock}

                    onChange={(e)=>

                        setProduct({

                            ...product,

                            stock:e.target.value

                        })

                    }

                />



                <button

                    className="btn btn-primary mt-3"

                    onClick={addProduct}

                >

                    Add Product

                </button>


            </div>





            <h3 className="mt-5">

                Product Inventory

            </h3>



            <table className="table table-bordered table-hover mt-3">


                <thead className="table-dark">


                    <tr>

                        <th>ID</th>

                        <th>Name</th>

                        <th>Price</th>

                        <th>Stock</th>


                    </tr>


                </thead>




                <tbody>


                    {

                        products.map(product=>(


                            <tr key={product.id}>


                                <td>{product.id}</td>

                                <td>{product.name}</td>

                                <td>₹ {product.price}</td>

                                <td>{product.stock}</td>


                            </tr>


                        ))

                    }


                </tbody>


            </table>



        </div>


    );

}


export default Products;