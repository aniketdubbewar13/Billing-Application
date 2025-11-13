import React, { useContext } from 'react'
import Menubar from './Components/Menubar/Menubar';
import { Routes , Route, useLocation, Navigate} from 'react-router-dom';
import Dashboard from './assets/pages/Dashboard/dashboard';
import Explore from './assets/pages/Explore/Explore';
import ManageCategory from './assets/pages/ManageCategory/ManageCategory';
import ManageItems from './assets/pages/ManageItems/ManageItems';
import ManageUser from './assets/pages/Manageuser/Manageuser';
import { Toaster } from 'react-hot-toast';
import Login from './assets/pages/Login/Login';
import OrderHistory from './assets/pages/OrderHistory/OrderHistory';
import { AppConstants } from './Util/constants';
import { AppContext } from './Context/AppContext';
import NotFound from './assets/pages/NotFound/NotFound';




const App = () => {

    const location = useLocation();

   const {auth} = useContext(AppContext);

   const LoginRoute = ({element}) =>{

    if(auth.token){
      return <Navigate to="/dashboard" />;
    }

    return element;

   }

   const ProtectRoute = ({element , allowedRoles}) => {

    if(!auth.token){
      return <Navigate to = "/login" replace />;
    }

    if(allowedRoles && !allowedRoles.includes(auth.role)){

      return< Navigate to="/dashboard" replace/>

    }

    return element;

   }


  return (
    <div>
     {location.pathname !== "/login" && <Menubar />}
   
     <Toaster />

     <Routes>
      <Route path="/dashboard" element={<Dashboard />} />
      <Route path="/explore" element={<Explore />} />
      {/* Admin only Routes */}
      <Route path="/manage-category" element={<ProtectRoute element = {<ManageCategory/>} allowedRoles={['ROLE_ADMIN']} />} />
      <Route path="/manage-items" element={<ProtectRoute element={<ManageItems />} allowedRoles={['ROLE_ADMIN']}/>} />
      <Route path="/manage-user" element={<ProtectRoute element={<ManageUser />} allowedRoles={['ROLE_ADMIN']} />} />


      <Route path="/login" element={<LoginRoute element={<Login/>} />}  />
      <Route path="/orders" element={<OrderHistory/>}/>
       <Route path="/" element={<Dashboard />} />
       <Route path="*" element={<NotFound />} />
       
     </Routes>
    </div>
  )
}

export default App;

