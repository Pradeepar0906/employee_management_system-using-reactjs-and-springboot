import React, { useEffect, useState } from 'react'
import { createEmployee, getEmployee, updateEmployee } from '../Service/EmployeeService'
import { useNavigate ,useParams} from 'react-router-dom'

const Employee = () => {
    const[first,setFirst]=useState("")
    const[last,setLast]=useState("")
    const[email,setEmail]=useState("")
    const[Phno,setPhno]=useState("")
    const navigate = useNavigate()
    const{id}=useParams()
    useEffect(()=>{
        if(id){
        getEmployee(id).then((response)=>{
            setFirst(response.data.firstname)
            setLast(response.data.lastname)
            setEmail(response.data.email)
            setPhno(response.data.pno)
            console.log(response.data)
            
        }).catch((err)=>{
            console.error(err)
        })}
    },[id])
    const saveorupdate = (e)=>{
        e.preventDefault()
        console.log('save clicked')
        const employee = {
        firstname: first,
        lastname: last,
        email: email,
        pno: Phno
        }

        console.log(employee)
        if(id){
            updateEmployee(id,employee).then((response)=>{
                console.log(response.data);
                navigate('/employees')
            }).catch((err)=>{
                console.log(err)
            })
        }
        else{
            createEmployee(employee)
            .then(() => navigate('/employees'))
            .catch(err => {
                console.error(err)
                alert("Employee not saved")
            })

        }
        

    }

  return (
    <div>
      <div>
        <h2>{id ? 'Update-Employee':'Add-Employee'}</h2>
        <form action="" onSubmit={saveorupdate}>
            <table>
                <tr>
                    <td><label htmlFor="">First Name</label></td>
                    <td><input type="text" placeholder='Enter Employee First Name' name='firstname' value={first} onChange={(e)=>{setFirst(e.target.value)}} /></td>
                </tr>
                <tr>
                    <td><label htmlFor="">Last Name</label></td>
                    <td><input type="text" placeholder='Enter Employee Last Name' name='Lastname' value={last} onChange={(e)=>{setLast(e.target.value)}} /></td>
                </tr>
                <tr>
                    <td><label htmlFor="">Email</label></td>
                    <td><input type="text" placeholder='Enter Employee Email' name='Email' value={email} onChange={(e)=>{setEmail(e.target.value)}} /></td>
                </tr>
                <tr>
                    <td><label htmlFor="">PhoneNumber</label></td>
                    <td><input type="text" placeholder='Enter Employee phonenumber' name='phonenumber' value={Phno} onChange={(e)=>{setPhno(e.target.value)}} /></td>
                </tr>
                
            </table>
            <button type='submit'>Submit</button>
        </form>
      </div>
    </div>
  )
}

export default Employee
