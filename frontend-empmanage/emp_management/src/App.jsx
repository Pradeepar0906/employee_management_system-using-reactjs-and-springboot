import React from 'react'
import ListOfEmployee from './Component/ListOfEmployee'
import Header from './Component/Header'
import Footer from './Component/Footer'
import {BrowserRouter, Route, Routes} from 'react-router-dom'
import Employee from './Component/Employee'

const App = () => {
  return (
    <>
    <BrowserRouter>
    <Header/>
    <Routes>
      <Route path='/' element={<ListOfEmployee/>}></Route>
      <Route path='/employees' element={<ListOfEmployee/>}></Route>
      <Route path='/add-employee' element={<Employee/>}></Route>
      <Route path='/update-employee/:id' element={<Employee/>}></Route>

    </Routes>
    <Footer/>
    </BrowserRouter>
    
    
    </>
  )
}

export default App
