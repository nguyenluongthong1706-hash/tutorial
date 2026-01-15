const root = document.getElementById('root');

const render = (content) => {
    root.innerHTML = content;
}

const navigate = (path)=>{
    history.pushState({},'',path);
    router();
}

const routes = {
    '/': () => {
        render("Trang homepage");
    },
    '/home': () => {
        render("Trang homepage");
    },
    '/about': () => {
        render("Trang about");
    },
}

const router = () => {
    const path = location.pathname || '/';
    const param = path.split('/').filter(Boolean);
    const query = new URLSearchParams(location.search);
    const filter = Object.fromEntries(query.entries());
    if(param.length === 0){
        render("Trang homepage");
        return;
    }
    if (param[0]=='product' && param[1]){
        render(`Chi tiết sản phẩm ${param[1]}`);
        return;
    }
    
    if (param[0] === 'product' && query) {
        render(`
            Danh sách sản phẩm <br>
            Tên: ${filter.name || 'tất cả'} <br>
            Giá từ: ${filter.minPrice || '0'} <br>
            Trang: ${filter.page || '1'}
        `);
        return;
    }
    if (routes['/'+ param[0]]){
        (routes['/'+ param[0]])();
    }
}

window.addEventListener('popstate', router)
router();