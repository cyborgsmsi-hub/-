function river(){
ctx.clearRect(0,0,canvas.width,canvas.height);

// تدرج مائي أعمق يشبه الفرات
let grad=ctx.createLinearGradient(0,0,0,canvas.height);
grad.addColorStop(0,"rgba(120,220,255,0.20)");
grad.addColorStop(0.5,"rgba(10,90,140,0.55)");
grad.addColorStop(1,"rgba(0,20,50,0.95)");
ctx.fillStyle=grad;

ctx.beginPath();

// تموّج طبيعي متعدد الطبقات (أقرب لحركة نهر حقيقي)
for(let x=0;x<=canvas.width;x+=1){

let wave1 = Math.sin(x*0.015 + t)*18;
let wave2 = Math.sin(x*0.007 + t*1.3)*28;
let wave3 = Math.sin(x*0.03 + t*0.7)*8;

// اتجاه جريان النهر (إحساس تيار)
let flow = x * 0.002;

let y = 110 + wave1 + wave2 + wave3 + flow;

ctx.lineTo(x,y);

// لمعان سطح الماء (انعكاس الشمس)
if(Math.random()>0.995){
ctx.fillStyle="rgba(255,255,255,0.25)";
ctx.fillRect(x,y,2,2);
}
}

ctx.lineTo(canvas.width,canvas.height);
ctx.lineTo(0,canvas.height);
ctx.closePath();
ctx.fill();

// خطوط تيار (water flow lines)
for(let i=0;i<3;i++){
ctx.strokeStyle="rgba(255,255,255,0.05)";
ctx.beginPath();
for(let x=0;x<canvas.width;x+=20){
let y=120+Math.sin(x*0.02+t+i)*10;
ctx.lineTo(x,y);
}
ctx.stroke();
}

t+=0.03;
requestAnimationFrame(river);
}