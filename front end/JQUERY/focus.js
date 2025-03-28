$(document).ready(()=>{
    $("input").focus(()=>{
        $("span").css("display","flex").fedOut(3000);
    });
});