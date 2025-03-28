// function add(a,b){
//     console.log(a+b)
// }

// add(10,20)

// let mul=function (a,b){
//     console.log(a*b)
// }
// mul(60,40)





// let div= (a,b)=>{
//     console.log(a/b)
// }
// div(60,40)



// (function (a,b){
//     console.log(a+b)
// }

// (30,40))



function grandparent(){
    console.log("hello");

    function parent(){
        console.log("hey")
        function child(){
            console.log("morning");
        }
        return child
    }
    return parent
}
grandparent()()()