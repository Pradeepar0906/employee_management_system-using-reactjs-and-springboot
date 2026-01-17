import React,{useEffect, useState} from 'react'
import { listEmployee } from '../Service/EmployeeService'
import { useNavigate } from 'react-router-dom'
import { DeleteEmployee } from '../Service/EmployeeService'

const ListOfEmployee = () => {
    const [employees,setEmployees] = useState([])
    useEffect(()=>{
        getAllEmployee()
    },[])
    const getAllEmployee = ()=>{
        listEmployee().then((response)=>{

            setEmployees(response.data);
        }).catch(error => {
            console.log(error);
        })
    }
    const navigate = useNavigate();
    const addNewEmployee =()=>{
        navigate('/add-employee')
    }
    const UpdateEmployee = (id)=>{
        navigate(`/update-employee/${id}`)
    }
    const deleteEmployee = (id)=>{
        DeleteEmployee(id).then((response)=> getAllEmployee()).catch((err)=> console.log(err))
    }
  return (
    <div>
        <button onClick={addNewEmployee}>Add Employee</button>
      <table border={1} cellSpacing={"5px"} cellPadding={"10px"}>
        <thead>
            <tr>
                <th>Employee_Id</th>
                <th>Employee_FirstName</th>
                <th>Employee_LastName</th>
                <th>Employee_Email</th>
                <th>Employee_PhoneNumber</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            {
                employees.map((e)=>{
                     return <tr  key={e.id}>
                <td>{e.id}</td>
                <td>{e.firstname}</td>
                <td>{e.lastname}</td>
                <td>{e.email}</td>
                <td>{e.pno}</td>
                <td><button onClick={()=> UpdateEmployee(e.id)}>Update</button> <button onClick={deleteEmployee(e.id)}>Delete</button></td>
            </tr>
                })
            }
        </tbody>
      </table>
    </div>
  )
}

export default ListOfEmployee
