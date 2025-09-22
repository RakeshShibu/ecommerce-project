import React, { useEffect, useState } from 'react'
import './App.css'
import { ProductList } from './ProductList';
import { CategoryFilter } from './CategoryFilter';

export const App = () => {

  const[products,SetProducts]=useState([]);
  const[categories,SetCategories]=useState([]);
  const[selectedCategory,SetSelectedCategory]=useState(null);
  const[searchTerm,setSearchTerm]=useState("");
  const[sortOrder,SetSortOrder]=useState("asc");


  useEffect(()=>{
    fetch('http://localhost:8080/api/products')
      .then(response => response.json())
      .then(data => SetProducts(data))
    fetch('http://localhost:8080/api/categories')
      .then(response => response.json())
      .then(data => SetCategories(data))
  },[])

  const handleSearchChange=(event)=>{
    setSearchTerm(event.target.value)
  };

  const handleSortChange=(event)=>{
    SetSortOrder(event.target.value)
  }

  const handleCategorySelect=(categoryId)=>{
       SetSelectedCategory(categoryId ? Number(categoryId) : null)
  }

  const filteredProducts=products
            .filter(product => {
              return(
                (selectedCategory ? product.category.id === selectedCategory:true) && product.name.toLowerCase().includes(searchTerm.toLowerCase())
              )
            }) 
            .sort((a,b)=>{
                if(sortOrder==="asc"){
                  return a.price-b.price;
                }else{
                  return b.price-a.price
                }

            })

  return (
    <div className="container">
        <h1 className='my-4'>Product Catalog</h1>
        <div className='row align-items-center mb-4'>
          <div className='col-md-3 col-sm-12 mb-2'>
            <CategoryFilter categories={categories} onSelect={handleCategorySelect}/>
          </div>
          <div className='col-md-5 col-sm-12 mb-2'>
            <input type="text"
            className='form-control' 
            placeholder='Search for products' onChange={handleSearchChange} />
          </div>
          <div className='col-md-4 col-sm-12 mb-2'>
            <select className='form-control' name="" id="" onChange={handleSortChange}>
            <option value="asc">Sort by Price : Low to High</option>
            <option value="desc">Sort by Price : High to Low</option>
            </select>
            
          </div>
        </div>
      {
        filteredProducts.length ? (
          //Display products
          <ProductList products={filteredProducts}/>
        ):(
          <p>No Product Found</p>
        )
      }
    </div>
  )
}

export default App