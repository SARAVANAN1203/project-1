const BASE_URL = "http://localhost:8080";

function login(){

     const email = document.getElementById("email").value;

     const password = document.getElementById("password").value;

     fetch(BASE_URL + "/auth/login", {
         method : "POST" ,
         headers : {
            "Contgent_Type": "application/json"
            },

            body: JSON.stringify({
            email: email,
            password : password
            })
     })
     .then(response => response.text())
     .then(token => {
          localStorage.setItem("token", token):

          alert("Login Successful");
          })

          .catch(error => console.log(error));

 function loadMovies() {
          fetch(BASE_URL + "/movies")
          .then(response => response.json())
          .then(data => {
               const movieList = document.getElementById("movieList");
               movieList.innerHTML ="";
               data.forEach(movie => {
                  let li = document.createelement("li");

                   li.innerText = movie.title + " _ " + movie.genre;

                   movieList.appendChild(li);
               }):
          }):
  }

  function bookSeats(){
            const seatInput = document.getElementById("seatIds").value;

             const seatIds = seatInput.split(",").map(Number);

             fetch(
                BASE_URL + "/booking/1/1", {
                    method : "POST",
                    headers : {
                       "Content-type" : "application/json"
                        },

                        body : JSON.stringify(seatIds)
                 }
              )
                        .then(response => response.text())
                        .then(data => {
                          alert(data);
                        });
   }
}