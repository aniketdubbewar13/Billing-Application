import { useContext, useState } from "react";
import "./Explore.css";
import { AppContext } from "../../../Context/AppContext";
import DisplayCategory  from "../../../Components/DisplayCategory/DisplayCategory";
import DisplayItems from "../../../Components/DisplayItems/DisplayItems";
import CartItems from "../../../Components/CartItems/CartItems";
import CartSummery from "../../../Components/CartSummery/CartSummery";
import CustomerForm from "../../../Components/CustomerForm/CustomerForm";

const Explore = () => {

     const { categories } = useContext(AppContext);
     
     const [selectedCategory, setSelectedCategory] = useState("");

     const[customerName, setCustomerName] = useState("");
     const[mobileNumber, setMobileNumber] = useState("");


  return (
    <div className="explore-container text-light">
      <div className="left-column">

        <div className="first-row" style={{overflowY: 'auto'}}>
          <DisplayCategory  
          selectedCategory={selectedCategory}
          setSelectedCategory={setSelectedCategory}
          categories={categories} />
        </div>

        <hr className="horizontal-line" />

        <div className="second-row" style={{overflowY: 'auto'}}>

          <DisplayItems  selectedCategory={selectedCategory} />
        </div>

      </div>

      <div className="right-column d-flex flex-column">

        <div className="customer-form-container" style={{height: '15%'}}>
           <CustomerForm
           
           customerName={customerName}
           mobileNumber={mobileNumber}
           setMobileNumber={setMobileNumber}
           setCustomerName={setCustomerName}
           
           
           
           />
        </div>

        <hr className="my-3 text-light" />

        <div className="cart-items-container" style={{height: '55%', overflowY: 'auto'}}>
          <CartItems />

        </div>
         <hr className="my-3 text-light" />
        <div className="cart-summary-container" style={{height: '30%'}}>
          <CartSummery 
          customerName={customerName}
           mobileNumber={mobileNumber}
           setMobileNumber={setMobileNumber}
           setCustomerName={setCustomerName}
           />
        </div>

      </div>

    </div>
  );
};

export default Explore;
