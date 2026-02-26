package com.example.internetchecking2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.internetchecking2.databinding.MyrecyclerItemBinding
import com.example.internetchecking2.model.Post
import com.example.internetchecking2.model.PostItem

class MyRecyclerAdapter: RecyclerView.Adapter<MyRecyclerAdapter.MyViewHolder>(){
    private val AllPosts = mutableListOf<PostItem>()
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyRecyclerAdapter.MyViewHolder {
        val binding = MyrecyclerItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return MyViewHolder(binding)
    }

    inner class MyViewHolder(private val binding: MyrecyclerItemBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(post: PostItem){
            binding.userid.text = post.id.toString()
            binding.title .text = post.title.toString()
            binding.body.text = post.body.toString()
        }
    }

    override fun onBindViewHolder(holder: MyRecyclerAdapter.MyViewHolder, position: Int) {
        val post = AllPosts[position]
        holder.bind(post)
    }

    override fun getItemCount(): Int {
        return AllPosts.size
    }

    fun setAllPost(posts:List<PostItem>){
        AllPosts.clear()
        AllPosts.addAll(posts)
        notifyDataSetChanged()
    }
}