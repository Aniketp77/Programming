const keyd = (()=>{
    document.body.style.background="linear-gradient(red,green)"
});
const keyup =(()=>{
    document.body.style.background="linear-gradient(yellow,blue)"
});
const mouseover = (()=>{
    document.body.style.background="linear-gradient(gray,red)"
});
const mouseout = (()=>{
    document.body.style.background="linear-gradient(orange,black)"
});

i=0;
$(document).ready(()=>{
    $("input").keypress (function(){
        $("span").text(i+=1);
    });
});