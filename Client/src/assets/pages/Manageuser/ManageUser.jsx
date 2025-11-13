import { useEffect, useState } from "react";
import UserForm from "../../../Components/UserForm/UserForm";
import UserList from "../../../Components/UserList/UserList";
import "./ManageUsers.css"
import { fetchUsers } from "../../../Components/Servicee/userService";
import toast from "react-hot-toast";
const ManageUser = () => {

    const[users, setUsers] = useState([]);
    const[loading ,setLoading] = useState(false);

    useEffect(() => {

      async function loadUsers(){

        try{
          setLoading(true);
         const response = await fetchUsers();
         setUsers(response.data);
        }catch(error){
          console.error(error);
          toast.error("Failed to fetch users");
        }finally{
          setLoading(false);
        }



      }
      loadUsers();


    },[]);




  return (
    <div className="users-container text-light">

      <div className="left-column">
         <UserForm setUsers={setUsers} />
      </div>

      <div className="right-column">
        <UserList users={users} setUsers={setUsers} />
      </div>

    </div>
  );
};

export default ManageUser;
